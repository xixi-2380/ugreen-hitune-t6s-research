(function(){
'use strict';
const $=id=>document.getElementById(id), model=window.T6sModel;
const labels={0:'无操作',1:'播放 / 暂停',2:'音量加',3:'音量减',4:'下一曲',5:'上一曲',6:'语音助手',7:'游戏模式',8:'降噪切换',9:'接听 / 挂断',11:'空间音效切换'};
const eqNames=['经典','爵士','电子','流行','古典','摇滚','低频增强','高频增强'];
const fieldNames={eq:'EQ 预设',noise:'降噪模式',game:'游戏模式',spatial:'空间音效',dual:'双连',highQuality:'高音质解码',language:'提示音语言',promptVolume:'提示音音量',gestures:'触控手势'};
const highQualityEffects='切换高音质模式可能使蓝牙重连，并关闭双连、游戏和降噪。';
const cmd={eq:5,ancMode:9,ancDepth:9,game:8,spatial:18,highQuality:11,dual:6,disconnectPeer:6,language:12,volume:17,gestures:10,find:7,customEq:33,activateCustomEq:5,reset:14};
let state={connection:'disconnected'}, busy=false,pending=null,gestureDirty=false,languageDirty=false,volumeDirty=false,currentPage='home',logRows=[],eqQueryPending=false;
let profiles=load('profiles',[]),draft=load('eqDraft',[{fc:60,gain:0},{fc:250,gain:0},{fc:1000,gain:0},{fc:4000,gain:0},{fc:12000,gain:0}]);
const native=!!window.Native;
let relay={busy:false,granted:false,phoneSessions:[],windowsSessions:[]};
function load(key,fallback){try{return JSON.parse(localStorage.getItem('t6s.'+key))||fallback;}catch(e){return fallback;}}
function save(key,value){localStorage.setItem('t6s.'+key,JSON.stringify(value));}
function toast(text){$('notice').textContent=text||'操作结束';$('notice').style.display='block';clearTimeout(toast.timer);toast.timer=setTimeout(()=>$('notice').style.display='none',5000);}
function el(tag,text,cls){const e=document.createElement(tag);if(text!==undefined)e.textContent=text;if(cls)e.className=cls;return e;}
function direct(action,args){if(native)Native.command(action,JSON.stringify(args||{}));else toast('离线预览：请在 Android APP 中连接耳机');}
function write(action,args){
  if(!native)return Promise.reject(Error('离线预览不能操作耳机'));
  if(busy)return Promise.reject(Error('上一项设置正在等待回读'));
  busy=true;render();
  return new Promise((resolve,reject)=>{
    const timer=setTimeout(()=>{if(pending){pending=null;busy=false;render();reject(Error('操作未确认，请刷新耳机状态'));}},7000);
    pending={action:action,command:cmd[action],nativeId:null,resolve:resolve,reject:reject,timer:timer};
    Native.command(action,JSON.stringify(args||{}));
  });
}
function finish(error,value){
  const p=pending;if(!p)return;pending=null;clearTimeout(p.timer);busy=false;render();
  if(error)p.reject(Error(error));else p.resolve(value);
}
function apply(action,args){write(action,args).catch(e=>toast(e.message));}
window.NativeEvents={receive(event){
  const data=event.data||{};
  if(event.type==='state'){
    if(state.connection==='connected'&&data.connection!=='connected'){
      if(pending)finish('控制连接已断开，请重新读取状态');
      gestureDirty=languageDirty=volumeDirty=eqQueryPending=false;
      $('eqQueryStatus').textContent='连接后可进行只读查询';
    }
    state=data;render();
  }
  else if(event.type==='transaction'){
    $('transaction').textContent=data.message||data.status;
    if(pending&&pending.command===data.command){
      if(data.status==='pending')pending.nativeId=data.id;
      if(pending.nativeId===data.id){
        if(['confirmed','acknowledged'].includes(data.status))finish(null,data);
        else if(['timeout','rejected','error'].includes(data.status))finish(data.message);
      }
    }
  }else if(event.type==='message'){toast(data.message);}
  else if(event.type==='operationError'){
    toast(data.message);if(pending&&pending.action===data.action)finish(data.message);
    if(data.action==='queryEq'){eqQueryPending=false;$('eqQueryStatus').textContent=data.message;render();}
  }else if(event.type==='eqQuery'){
    eqQueryPending=data.status==='pending';$('eqQueryStatus').textContent=data.message;render();
  }
  else if(event.type==='relay'){
    relay=Object.assign({},relay,data);
    $('relayStatus').textContent=data.message||data.error||(!relay.granted?'请先授予通知使用权以选择手机播放器':relay.windowsSessions.length?'已连接 Windows 配套程序':'Windows 暂无可控制播放器');
    renderRelay();if(data.message)toast(data.message);
  }
  else if(event.type==='devices'){renderDevices(data.devices||[]);}
  else if(event.type==='log'){logRows.push(data);if(logRows.length>500)logRows.shift();if($('logDialog').open)showLogs();}
  else if(event.type==='logs'){logRows=data.rows||[];showLogs();}
  else if(event.type==='import'){
    try{
      if(data.format!=='t6s-studio/1'||!Array.isArray(data.profiles)||data.profiles.length>100)throw Error('不是有效的 T6s Studio 方案文件');
      data.profiles.forEach(model.validateProfile);
      if(confirm('导入 '+data.profiles.length+' 个方案？仅保存本机，不会自动写入耳机。')){
        profiles=profiles.concat(data.profiles);save('profiles',profiles);renderProfiles();toast('方案已导入');
      }
    }catch(e){toast(e.message);}
  }
}};
function page(name){
  currentPage=name;document.querySelectorAll('.page').forEach(x=>x.classList.toggle('active',x.id==='page-'+name));
  document.querySelectorAll('nav button').forEach(x=>x.classList.toggle('selected',x.dataset.page===name));window.scrollTo(0,0);render();
}
document.querySelectorAll('[data-page]').forEach(b=>b.addEventListener('click',()=>page(b.dataset.page)));
function battery(v,box){if(v===undefined||v===255||v===0)return '—';return (box&&v>100?v-128:Math.min(v,100))+'%';}
function render(){
  const connected=state.connection==='connected',fresh=connected&&state.readAt&&Date.now()-state.readAt<30000;
  $('connectionTag').textContent=connected?'控制已连接':state.connection==='connecting'?'连接中…':native?'尚未连接':'离线预览';
  $('connectButton').disabled=state.connection==='connecting';$('refreshButton').disabled=!connected||busy;
  $('disconnectButton').disabled=!connected&&state.connection!=='connecting';
  $('findStop').disabled=!connected;
  $('deviceTitle').textContent=load('alias','HiTune T6s');
  $('versionLine').textContent=state.leftVersion?'固件 L '+state.leftVersion+'  ·  R '+(state.rightVersion||'—'):'连接后读取耳机实际状态';
  $('leftBattery').textContent=battery(state.leftBattery);$('rightBattery').textContent=battery(state.rightBattery);$('caseBattery').textContent=battery(state.caseBattery,true);
  $('freshness').textContent=state.readAt?(fresh?'刚刚 · 实际读回':'读回已过期，请刷新'):'尚未读取';
  document.querySelectorAll('[data-write]').forEach(b=>b.disabled=!fresh||busy);
  document.querySelectorAll('[data-action]').forEach(b=>b.classList.toggle('chosen',
    b.dataset.action==='ancDepth'?Number(b.dataset.value)===state.noise:Number(b.dataset.value)===(state.noise===undefined?-1:state.noise&15)));
  $('noiseValue').textContent=state.noise===undefined?'—':'协议值 '+state.noise;
  $('eqValue').textContent=state.eq===160?'自定义模式':eqNames[state.eq]||'尚未读取';
  document.querySelectorAll('#eqPresets button').forEach((b,i)=>{b.classList.toggle('chosen',i===state.eq);b.disabled=!fresh||busy;});
  ['game','spatial','highQuality','dual'].forEach(k=>{const b=$(k+'Toggle');b.textContent=state[k]===undefined?'—':state[k]?'已开启':'已关闭';b.classList.toggle('on',!!state[k]);});
  if(state.knownFirmware030){
    const dual=$('dualToggle');
    if(state.dual===255){dual.textContent='不可用';dual.classList.remove('on');}
    if(state.highQuality){dual.disabled=true;$('gameToggle').disabled=true;}
  }
  const codec=v=>v===0?'SBC':v===2?'AAC':v===255?'LDAC':'未报告';
  $('codecLine').textContent=state.knownFirmware030
    ?'0.3.0 支持 LDAC 协商，耳机未提供当前编码读回'
    :'设备 1 '+codec(state.codec1)+' · 设备 2 '+codec(state.codec2);
  if(!languageDirty)$('language').value=state.language===undefined?'':String(state.language);
  if(!volumeDirty&&state.promptVolume!==undefined)$('promptVolume').value=state.promptVolume;
  $('volumeLabel').textContent=$('promptVolume').value;
  $('promptReadback').textContent='耳机读回：'+(state.promptVolume===undefined?'尚未取得音量':state.promptVolume+' 级')+(volumeDirty?' · 有未提交修改':'');
  $('volumeApply').disabled=!fresh||busy||(!volumeDirty&&state.promptVolume===undefined);
  $('languageApply').disabled=!fresh||busy||$('language').value==='';
  document.querySelectorAll('.gesture-select option[data-experimental]').forEach(option=>{
    option.disabled=!state.knownFirmware030;
  });
  if(!gestureDirty&&Array.isArray(state.gestures))document.querySelectorAll('.gesture-select').forEach((s,i)=>s.value=state.gestures[i]);
  if(!gestureDirty&&!Array.isArray(state.gestures))document.querySelectorAll('.gesture-select').forEach(s=>s.value='');
  $('gestureStatus').textContent=gestureDirty?'有未提交修改':Array.isArray(state.gestures)?'显示最近一次耳机读回':'尚未读到八项手势';
  $('gestureApply').disabled=!fresh||busy||!Array.isArray(state.gestures)||Array.from(document.querySelectorAll('.gesture-select')).some(s=>s.value==='');
  const supported=state.customEqSupported===true;
  const rcspFirst=state.knownFirmware030===true;
  $('eqCapability').textContent=supported?'已读到有效频段':rcspFirst?'杰理路径待验证':'尚未验证';$('eqCapability').classList.toggle('amber',!supported);
  $('customTag').textContent=supported?'耳机频段可用':'本机草稿';
  $('customDescription').textContent=rcspFirst?'0.3.0 的绿联协议没有自定义 EQ 命令入口。可读取杰理频段并复制到本机草稿。':'可先编辑和保存曲线草稿。绿联协议需要同一连接中有效的频段读回，才开放写入。';
  $('queryEqButton').hidden=rcspFirst;
  $('eqQueryStatus').hidden=rcspFirst;
  $('queryEqButton').disabled=!connected||busy||eqQueryPending;$('loadDeviceEqButton').disabled=!supported||busy;
  $('sendEqButton').disabled=!supported||!fresh||busy||eqQueryPending;$('activateEqButton').disabled=!supported||!fresh||busy;
  const rcspDraft=state.rcspEqBands;
  $('copyRcspEq').disabled=busy||!model.editableEqDraft(rcspDraft);
  $('copyRcspEq').title=rcspDraft&&rcspDraft.length&&!model.editableEqDraft(rcspDraft)?'读回增益超出当前草稿编辑范围':'';
  document.querySelectorAll('[data-rcsp]').forEach(button=>{
    const field=button.dataset.rcsp;
    button.disabled=!native||!connected||busy||!!state[field+'Pending'];
    $(field).textContent=state[field]||'等待查询';
  });
  renderPhones();renderRelayButtons();
}
function renderRelay(){
  for(const [id,rows] of [['phonePlayer',relay.phoneSessions],['windowsPlayer',relay.windowsSessions]]){
    const select=$(id),previous=select.value;select.replaceChildren();
    const empty=el('option','请选择播放器');empty.value='';select.append(empty);
    for(const row of rows){const option=el('option',row.name+' · '+row.state);option.value=row.id;select.append(option);}
    select.value=rows.some(row=>row.id===previous)?previous:'';
  }
  renderRelayButtons();
}
function renderRelayButtons(){
  const disabled=!native||relay.busy||!relay.granted||!$('phonePlayer').value||!$('windowsPlayer').value||state.dual!==1||state.connection!=='connected';
  $('toPhone').disabled=$('toWindows').disabled=disabled;
  $('relayPair').disabled=$('relayRefresh').disabled=!native||relay.busy;
}
$('relayPermission').onclick=()=>{
  if(native&&confirm('播放器控制需要系统“通知使用权”。该权限允许接收通知；T6s Studio 仅使用媒体会话，不读取或保存通知内容。前往系统设置？'))Native.relayPermission();
};
$('relayPair').onclick=()=>{if(native)Native.relayPair($('relayCode').value);};
$('relayRefresh').onclick=()=>{if(native)Native.relayRefresh();};
$('phonePlayer').onchange=$('windowsPlayer').onchange=renderRelayButtons;
function transfer(target){
  if(!native||relay.busy)return;
  relay.busy=true;renderRelayButtons();$('relayStatus').textContent='正在协调两端播放器…';
  Native.relayTransfer(target,$('phonePlayer').value,$('windowsPlayer').value);
}
$('toPhone').onclick=()=>transfer('phone');$('toWindows').onclick=()=>transfer('windows');
function renderDevices(devices){
  $('devices').replaceChildren();
  devices.sort((a,b)=>Number(b.knownT6s)-Number(a.knownT6s));
  for(const d of devices){
    const button=el('button',undefined,'device');button.append(el('b',d.name),el('small',d.knownT6s?'匹配 T6s':'其他已配对设备 · 仅用于已改名的 T6s'));
    button.onclick=()=>{
      if(!d.knownT6s&&!confirm('请确认这是改过名称的 HiTune T6s（WS205）。其他型号不能使用此控制协议。'))return;
      $('deviceDialog').close();Native.connect(d.address);
    };$('devices').append(button);
  }
  if(!devices.length)$('devices').append(el('p',native?'未读取到设备，请授权并在系统中配对':'浏览器离线预览没有蓝牙连接'));
}
$('connectButton').onclick=()=>{$('deviceDialog').showModal();if(native)Native.devices();else renderDevices([]);};
$('reloadDevices').onclick=()=>{if(native)Native.devices();};
$('closeDevices').onclick=()=>$('deviceDialog').close();
$('refreshButton').onclick=()=>direct('refresh');
$('disconnectButton').onclick=()=>{if(native)Native.disconnect();};
document.querySelectorAll('[data-action]').forEach(b=>b.onclick=()=>apply(b.dataset.action,{value:Number(b.dataset.value)}));
eqNames.forEach((name,value)=>{const b=el('button',name);b.onclick=()=>apply('eq',{value:value});$('eqPresets').append(b);});
const factoryMode=$('factoryEqMode');
eqNames.forEach((name,mode)=>{
  const option=el('option',name);
  option.value=String(mode);
  factoryMode.append(option);
});
function renderFactoryEq(){
  const preset=window.T6sFactoryEq.presets[Number(factoryMode.value)];
  $('factoryEqGain').textContent='总增益 '+preset.overallDb+' dB · '+preset.filters.length+' 段';
  const rows=preset.filters.map(filter=>{
    const row=el('tr');
    for(const value of [filter.index+1,filter.hz,filter.db,filter.q])row.append(el('td',String(value)));
    return row;
  });
  $('factoryEqFilters').replaceChildren(...rows);
}
factoryMode.onchange=renderFactoryEq;
$('factoryEq').ontoggle=()=>{
  if(!$('factoryEq').open)return;
  if(Number.isInteger(state.eq)&&eqNames[state.eq])factoryMode.value=String(state.eq);
  renderFactoryEq();
};
document.querySelectorAll('[data-toggle]').forEach(b=>b.onclick=()=>{
  const action=b.dataset.toggle,on=!state[action];
  if(action==='dual'&&!on&&!confirm('关闭双连可能断开另一台设备。继续？'))return;
  if(action==='highQuality'&&state.knownFirmware030&&!confirm(highQualityEffects+'继续切换？'))return;
  apply(action,{on:on});
});
['左耳','右耳'].forEach((ear,side)=>{
  $('gestures').append(el('h4',ear,'gesture-ear'));
  ['单击','双击','三击','长按'].forEach((name,j)=>{
    const i=side*4+j,row=el('div',undefined,'gesture-row'),label=el('label',name),select=el('select',undefined,'gesture-select');
    select.id='gesture-'+i;label.htmlFor=select.id;
    const unknown=el('option','尚未读取');unknown.value='';unknown.disabled=true;select.append(unknown);
    model.options[i].forEach(v=>{
      const experimental=j===1&&model.experimentalDoubleTap.includes(v);
      const option=el('option',experimental?labels[v]+'（实验）':labels[v]);
      option.value=v;
      if(experimental)option.dataset.experimental='';
      select.append(option);
    });
    select.value='';select.onchange=()=>{gestureDirty=true;render();};row.append(label,select);$('gestures').append(row);
  });
});
$('gestureApply').onclick=()=>{const values=Array.from(document.querySelectorAll('.gesture-select')).map(s=>Number(s.value));write('gestures',{values:values}).then(()=>{gestureDirty=false;render();}).catch(e=>toast(e.message));};
$('gestureRevert').onclick=()=>{gestureDirty=false;render();};
$('language').onchange=()=>{languageDirty=true;render();};
$('languageApply').onclick=()=>write('language',{value:Number($('language').value)}).then(()=>{languageDirty=false;render();}).catch(e=>toast(e.message));
$('promptVolume').oninput=()=>{volumeDirty=true;render();};
$('volumeApply').onclick=()=>write('volume',{value:Number($('promptVolume').value)}).then(()=>{volumeDirty=false;render();}).catch(e=>toast(e.message));
function renderBands(){
  $('eqBands').replaceChildren();
  draft.forEach((band,i)=>{
    const row=el('div',undefined,'eq-band'),fc=el('input'),gain=el('input'),out=el('output',String(band.gain));
    fc.type='number';fc.min=1;fc.max=65535;fc.value=band.fc;fc.setAttribute('aria-label','频率字段 '+(i+1));
    fc.onchange=()=>{band.fc=Number(fc.value);};
    gain.type='range';gain.min=-6;gain.max=6;gain.step=1;gain.value=band.gain;gain.setAttribute('aria-label','频段 '+(i+1)+' 增益');
    gain.oninput=()=>{band.gain=Number(gain.value);out.textContent=band.gain;};row.append(fc,gain,out);$('eqBands').append(row);
  });
}
$('saveEqDraftButton').onclick=()=>{try{model.validateProfile({name:'草稿',settings:{},eqDraft:draft});save('eqDraft',draft);toast('曲线草稿已保存本机');}catch(e){toast(e.message);}};
$('queryEqButton').onclick=()=>{if(native)direct('queryEq');else toast('离线预览不能查询耳机');};
document.querySelectorAll('[data-rcsp]').forEach(button=>button.onclick=()=>direct(button.id));
$('copyRcspEq').onclick=()=>{
  if(!model.editableEqDraft(state.rcspEqBands)||!confirm('用耳机当前读回的曲线替换正在编辑的草稿？'))return;
  draft=state.rcspEqBands.map(({fc,gain})=>({fc,gain}));
  renderBands();toast('已复制到编辑器，可点“保存草稿”保存在手机');
};
$('loadDeviceEqButton').onclick=()=>{if(state.customEq){draft=JSON.parse(JSON.stringify(state.customEq));renderBands();toast('已载入耳机曲线');}};
$('sendEqButton').onclick=()=>{
  if(!state.customEqSupported)return;
  if(!confirm('写入读回频段对应的增益？本机草稿的频率必须与耳机槽位一致。'))return;
  write('customEq',{bands:draft}).then(()=>toast('耳机读回的曲线与草稿一致')).catch(e=>toast(e.message));
};
$('activateEqButton').onclick=()=>apply('activateCustomEq');
function renderPhones(){
  $('phones').replaceChildren();
  for(const p of state.phones||[]){
    const div=el('div',undefined,'phone-item');div.append(el('b',p.name||'设备 '+p.slot),el('small','连接槽位 '+p.slot+' · 已连接，当前音源未知'));
    const b=el('button','关闭双连并断开此设备');b.disabled=state.connection!=='connected'||busy;
    b.onclick=()=>{if(confirm('关闭双连并断开“'+p.name+'”？此操作会改变连接状态。'))apply('disconnectPeer',{slot:p.slot,mac:p.mac});};
    div.append(b);$('phones').append(div);
  }
  if(!(state.phones||[]).length)$('phones').append(el('p','尚无新鲜的已连接设备列表'));
}
function find(side){if(confirm('确认耳机未佩戴后，开始提示声？最长 30 秒。'))apply('find',{side:side,on:true});}
$('findLeft').onclick=()=>find(1);$('findRight').onclick=()=>find(2);
$('findStop').onclick=()=>direct('findStop');
$('factoryReset').onclick=()=>{if(prompt('恢复出厂会重置耳机。请输入 RESET 确认：')==='RESET')apply('reset',{confirmation:'RESET'});};
function renderProfiles(){
  $('profiles').replaceChildren();
  profiles.forEach((p,i)=>{
    const card=el('div',undefined,'card profile-card');card.append(el('h3',p.name));
    card.append(el('p',Object.keys(p.settings||{}).map(k=>fieldNames[k]||k).join(' · ')||'仅 EQ 草稿'));
    const actions=el('div',undefined,'actions'),applyButton=el('button','查看差异 / 应用','primary'),loadDraft=el('button','载入 EQ 草稿'),remove=el('button','删除');
    applyButton.onclick=async()=>{
      try{
        const plan=model.plan(p,state);
        if(!plan.length){toast('设置与当前回读一致');return;}
        if(state.connection!=='connected')throw Error('请先连接并刷新耳机状态');
        const notes=[];
        if(state.knownFirmware030&&plan.some(item=>item.field==='highQuality'))notes.push(highQualityEffects);
        if(state.knownFirmware030&&plan.some(item=>item.field==='spatial'))notes.push('切换空间音效可能将 EQ 预设重置为经典。');
        if(!confirm('将按顺序核对并设置：\n'+plan.map(a=>fieldNames[a.field]+' → '+JSON.stringify(a.value)).join('\n')+'\n'+notes.join('\n')))return;
        for(const item of plan){
          if(JSON.stringify(state[item.field])!==JSON.stringify(item.value))await write(item.action,item.args);
        }
        const remaining=model.plan(p,state);
        if(remaining.length)throw Error('回读仍有差异：'+remaining.map(item=>fieldNames[item.field]).join('、'));
        toast('方案中的设置均已得到对应确认');
      }catch(e){toast('方案停止：'+e.message+'。已完成的项目不会自动回滚。');}
    };
    loadDraft.disabled=!p.eqDraft;loadDraft.onclick=()=>{draft=JSON.parse(JSON.stringify(p.eqDraft));renderBands();page('sound');};
    remove.onclick=()=>{if(confirm('删除这个本机方案？')){profiles.splice(i,1);save('profiles',profiles);renderProfiles();}};
    actions.append(applyButton,loadDraft,remove);card.append(actions);$('profiles').append(card);
  });
  if(!profiles.length)$('profiles').append(el('p','还没有方案。连接后可保存实际读回的设置。','empty'));
}
$('saveProfile').onclick=()=>{try{
  const name=$('profileName').value.trim();if(!state.readAt)throw Error('请先读取耳机设置');
  const p=model.fromState(name,state,JSON.parse(JSON.stringify(draft)));profiles.push(p);save('profiles',profiles);renderProfiles();$('profileName').value='';toast('方案已保存本机');
}catch(e){toast(e.message);}};
$('exportProfiles').onclick=()=>exportJson({format:'t6s-studio/1',profiles:profiles},'T6s-profiles.json');
$('importProfiles').onclick=()=>{if(native)Native.importJson();else toast('请在 Android APP 中导入方案');};
$('aliasInput').value=load('alias','');
$('saveAlias').onclick=()=>{save('alias',$('aliasInput').value.trim()||'HiTune T6s');render();toast('本机别名已保存');};
function showLogs(){$('logs').textContent=logRows.slice(-300).map(r=>new Date(r.time).toLocaleTimeString()+' '+r.kind+' '+r.value).join('\n')||'当前没有记录';}
function exportJson(value,name){if(native)Native.exportJson(JSON.stringify(value,null,2),name);else{
  const a=document.createElement('a');a.href=URL.createObjectURL(new Blob([JSON.stringify(value,null,2)],{type:'application/json'}));a.download=name;a.click();setTimeout(()=>URL.revokeObjectURL(a.href),1000);
}}
$('logButton').onclick=()=>{$('logDialog').showModal();if(native)Native.logs();else showLogs();};
$('closeLogs').onclick=()=>$('logDialog').close();$('readLogs').onclick=()=>{if(native)Native.logs();};
$('exportLogs').onclick=()=>exportJson({format:'t6s-studio-capture/1',state:state,records:logRows},'T6s-capture.json');
renderBands();renderProfiles();render();if(native)Native.snapshot();else $('transaction').textContent='浏览器离线预览 · 不连接耳机，不模拟写入成功';
setInterval(render,5000);
})();
