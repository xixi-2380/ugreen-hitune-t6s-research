param([switch]$StatusOnly, [int]$Port = 8766)
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Runtime.WindowsRuntime
$null = [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager, Windows.Media.Control, ContentType=WindowsRuntime]
$awaitMethod = [System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object {
    $_.Name -eq 'AsTask' -and $_.IsGenericMethod -and $_.GetGenericArguments().Count -eq 1 -and
    $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -eq 'IAsyncOperation`1'
} | Select-Object -First 1
function Await-WinRT($Operation, [Type]$ResultType) {
    $task = $awaitMethod.MakeGenericMethod($ResultType).Invoke($null, @($Operation))
    if (-not $task.Wait(4000)) { throw 'Windows media API timed out' }
    return $task.Result
}
$manager = Await-WinRT ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager]::RequestAsync()) ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager])
$sessions = @{}
function Get-MediaStatus {
    $active = @($manager.GetSessions())
    $rows = @()
    foreach ($session in $active) {
        $key = $null
        foreach ($entry in @($sessions.GetEnumerator())) {
            if ([object]::ReferenceEquals($entry.Value, $session)) { $key = $entry.Key; break }
        }
        if (-not $key) { $key = [guid]::NewGuid().ToString('N'); $sessions[$key] = $session }
        $info = $session.GetPlaybackInfo()
        $rows += @{id=$key; name=$session.SourceAppUserModelId; state=$info.PlaybackStatus.ToString(); canPlay=$info.Controls.IsPlayEnabled; canPause=$info.Controls.IsPauseEnabled}
    }
    foreach ($key in @($sessions.Keys)) {
        $found = $false
        foreach ($session in $active) { if ([object]::ReferenceEquals($sessions[$key], $session)) { $found = $true; break } }
        if (-not $found) { $sessions.Remove($key) }
    }
    return @{ok=$true; sessions=@($rows); transport='usb-loopback'; protocol=1}
}
function Invoke-MediaControl($Request) {
    $null = Get-MediaStatus
    $id = [string]$Request.id; $action = [string]$Request.action
    if (-not $sessions.ContainsKey($id)) { throw 'Selected Windows session ended; refresh and select again' }
    $session = $sessions[$id]; $info = $session.GetPlaybackInfo()
    if ($action -eq 'play') {
        if ($info.PlaybackStatus.ToString() -ne 'Playing') {
            if (-not $info.Controls.IsPlayEnabled) { throw 'Selected player cannot resume' }
            if (-not (Await-WinRT ($session.TryPlayAsync()) ([bool]))) { throw 'Windows player rejected play' }
        }
        $wanted = 'Playing'
    } elseif ($action -eq 'pause') {
        if ($info.PlaybackStatus.ToString() -eq 'Playing') {
            if (-not $info.Controls.IsPauseEnabled) { throw 'Selected player cannot pause' }
            if (-not (Await-WinRT ($session.TryPauseAsync()) ([bool]))) { throw 'Windows player rejected pause' }
        }
        $wanted = 'Paused'
    } else { throw 'Only explicit play and pause are supported' }
    $deadline = [DateTime]::UtcNow.AddSeconds(2)
    do {
        $actual = $session.GetPlaybackInfo().PlaybackStatus.ToString()
        if (($wanted -eq 'Playing' -and $actual -eq 'Playing') -or ($wanted -eq 'Paused' -and $actual -in @('Paused','Stopped','Closed'))) {
            return @{ok=$true; state=$actual; id=$id}
        }
        Start-Sleep -Milliseconds 80
    } while ([DateTime]::UtcNow -lt $deadline)
    throw 'Player did not report the requested state; handoff stopped'
}
if ($StatusOnly) { Get-MediaStatus | ConvertTo-Json -Depth 6 -Compress; exit }
if ($Port -lt 1024 -or $Port -gt 65535) { throw 'Invalid port' }
$random = New-Object byte[] 16
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create(); $rng.GetBytes($random); $rng.Dispose()
$token = -join ($random | ForEach-Object { $_.ToString('x2') })
$listener = [System.Net.Sockets.TcpListener]::new([System.Net.IPAddress]::Loopback, $Port)
$listener.Start()
Write-Host "T6s USB relay: 127.0.0.1:$Port"
Write-Host "Pairing code: $token"
Write-Host 'Keep this window open. Ctrl+C stops the relay. No audio changes until a phone request.'
try {
    while ($true) {
        $client = $listener.AcceptTcpClient()
        try {
            $stream = $client.GetStream(); $stream.ReadTimeout = 5000; $stream.WriteTimeout = 5000
            $reader = [System.IO.StreamReader]::new($stream, [System.Text.Encoding]::ASCII, $false, 1024, $true)
            $line = $reader.ReadLine(); $parts = $line.Split(' ')
            $headers = @{}; $headerSize = $line.Length
            while (($line = $reader.ReadLine()) -ne '') {
                if ($null -eq $line) { throw 'Incomplete request' }
                $headerSize += $line.Length; if ($headerSize -gt 8192) { throw 'Headers too long' }
                $colon = $line.IndexOf(':'); if ($colon -gt 0) { $headers[$line.Substring(0,$colon).ToLowerInvariant()] = $line.Substring($colon+1).Trim() }
            }
            if ($headers['x-t6s-token'] -cne $token) { $code = 403; $result = @{ok=$false; error='Pairing code mismatch'} }
            elseif ($parts[0] -eq 'GET' -and $parts[1] -eq '/status') { $code=200; $result=Get-MediaStatus }
            elseif ($parts[0] -eq 'POST' -and $parts[1] -eq '/control') {
                $length = [int]$headers['content-length']; if ($length -le 0 -or $length -gt 2048) { throw 'Invalid body length' }
                $chars = New-Object char[] $length; $at=0
                while ($at -lt $length) { $n=$reader.Read($chars,$at,$length-$at); if ($n -eq 0) { throw 'Incomplete body' }; $at+=$n }
                $request = (-join $chars) | ConvertFrom-Json
                $result=Invoke-MediaControl $request; $code=200
            } else { $code=404; $result=@{ok=$false; error='Unknown endpoint'} }
        } catch { $code=400; $result=@{ok=$false; error=$_.Exception.Message} }
        try {
            $bytes = [System.Text.Encoding]::UTF8.GetBytes(($result | ConvertTo-Json -Depth 6 -Compress))
            $head = [System.Text.Encoding]::ASCII.GetBytes("HTTP/1.1 $code Result`r`nContent-Type: application/json; charset=utf-8`r`nContent-Length: $($bytes.Length)`r`nConnection: close`r`n`r`n")
            $stream.Write($head,0,$head.Length); $stream.Write($bytes,0,$bytes.Length); $stream.Flush()
        } catch {} finally { $client.Close() }
    }
} finally { $listener.Stop() }
