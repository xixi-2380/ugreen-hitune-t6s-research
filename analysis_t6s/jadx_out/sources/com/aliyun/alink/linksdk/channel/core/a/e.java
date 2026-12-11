package com.aliyun.alink.linksdk.channel.core.a;

import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.h2.api.Profile;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.MqttConfigure;
import java.lang.reflect.Field;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Properties;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttToken;
import org.eclipse.paho.client.mqttv3.MqttAsyncClient;
import org.eclipse.paho.client.mqttv3.MqttClientPersistence;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttPingSender;
import org.eclipse.paho.client.mqttv3.internal.ExceptionHelper;
import org.eclipse.paho.client.mqttv3.internal.NetworkModule;
import org.eclipse.paho.client.mqttv3.internal.SSLNetworkModule;
import org.eclipse.paho.client.mqttv3.internal.TCPNetworkModule;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;
import org.eclipse.paho.client.mqttv3.internal.websocket.WebSocketNetworkModule;
import org.eclipse.paho.client.mqttv3.internal.websocket.WebSocketSecureNetworkModule;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class e extends MqttAsyncClient {
    public e(String str, String str2, MqttClientPersistence mqttClientPersistence) {
        super(str, str2, mqttClientPersistence);
    }

    private NetworkModule a(String str, MqttConnectOptions mqttConnectOptions) throws MqttException {
        URISyntaxException uRISyntaxException;
        SSLSocketFactoryFactory sSLSocketFactoryFactory;
        String[] enabledCipherSuites;
        SSLSocketFactoryFactory sSLSocketFactoryFactory2;
        String[] enabledCipherSuites2;
        com.aliyun.alink.linksdk.channel.core.b.a.a("IoTMqttAsyncClient", "createNetworkModule 115 address=" + str + ", client=" + this);
        SocketFactory socketFactory = mqttConnectOptions.getSocketFactory();
        int iValidateURI = MqttConnectOptions.validateURI(str);
        try {
            URI uri = new URI(str);
            if (uri.getHost() == null) {
                try {
                    if (str.contains("_")) {
                        try {
                            Field declaredField = URI.class.getDeclaredField("host");
                            declaredField.setAccessible(true);
                            declaredField.set(uri, a(str.substring(uri.getScheme().length() + 3)));
                        } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException | SecurityException e10) {
                            throw ExceptionHelper.createMqttException(e10.getCause());
                        }
                    }
                } catch (URISyntaxException e11) {
                    uRISyntaxException = e11;
                    StringBuilder sbS = D0.c.s("Malformed URI: ", str, ", ");
                    sbS.append(uRISyntaxException.getMessage());
                    throw new IllegalArgumentException(sbS.toString());
                }
            }
            String host = uri.getHost();
            int port = uri.getPort();
            if (iValidateURI == 0) {
                if (port == -1) {
                    port = 1883;
                }
                if (socketFactory == null) {
                    socketFactory = SocketFactory.getDefault();
                } else if (socketFactory instanceof SSLSocketFactory) {
                    throw ExceptionHelper.createMqttException(32105);
                }
                TCPNetworkModule tCPNetworkModule = new TCPNetworkModule(socketFactory, host, port, getClientId());
                tCPNetworkModule.setConnectTimeout(mqttConnectOptions.getConnectionTimeout());
                return tCPNetworkModule;
            }
            if (iValidateURI != 1) {
                if (iValidateURI == 3) {
                    if (port == -1) {
                        port = 80;
                    }
                    if (socketFactory == null) {
                        socketFactory = SocketFactory.getDefault();
                    } else if (socketFactory instanceof SSLSocketFactory) {
                        throw ExceptionHelper.createMqttException(32105);
                    }
                    WebSocketNetworkModule webSocketNetworkModule = new WebSocketNetworkModule(socketFactory, str, host, port, getClientId());
                    webSocketNetworkModule.setConnectTimeout(mqttConnectOptions.getConnectionTimeout());
                    return webSocketNetworkModule;
                }
                if (iValidateURI != 4) {
                    return null;
                }
                if (port == -1) {
                    port = Profile.DEFAULT_PORT;
                }
                if (socketFactory == null) {
                    SSLSocketFactoryFactory sSLSocketFactoryFactory3 = new SSLSocketFactoryFactory();
                    Properties sSLProperties = mqttConnectOptions.getSSLProperties();
                    if (sSLProperties != null) {
                        sSLSocketFactoryFactory3.initialize(sSLProperties, null);
                    }
                    sSLSocketFactoryFactory2 = sSLSocketFactoryFactory3;
                    socketFactory = sSLSocketFactoryFactory3.createSocketFactory(null);
                } else {
                    if (!(socketFactory instanceof SSLSocketFactory)) {
                        throw ExceptionHelper.createMqttException(32105);
                    }
                    sSLSocketFactoryFactory2 = null;
                }
                WebSocketSecureNetworkModule webSocketSecureNetworkModule = new WebSocketSecureNetworkModule((SSLSocketFactory) socketFactory, str, host, port, getClientId());
                webSocketSecureNetworkModule.setSSLhandshakeTimeout(mqttConnectOptions.getConnectionTimeout());
                if (sSLSocketFactoryFactory2 != null && (enabledCipherSuites2 = sSLSocketFactoryFactory2.getEnabledCipherSuites(null)) != null) {
                    webSocketSecureNetworkModule.setEnabledCiphers(enabledCipherSuites2);
                }
                return webSocketSecureNetworkModule;
            }
            StringBuilder sb2 = new StringBuilder("createNetworkModule channel(2-TLS,8-ITLS)=");
            o.z(MqttConfigure.SECURE_MODE, ",host=", host, ", port=", sb2);
            sb2.append(port);
            com.aliyun.alink.linksdk.channel.core.b.a.b("IoTMqttAsyncClient", sb2.toString());
            if (port == -1) {
                port = 1883;
            }
            if (MqttConfigure.SECURE_MODE == 8) {
                a aVar = new a();
                aVar.c = MqttConfigure.productKey;
                aVar.f15273d = MqttConfigure.productSecret;
                if (TextUtils.isEmpty(host)) {
                    aVar.f15271a = aVar.c + aVar.f15271a;
                } else {
                    aVar.f15271a = host;
                }
                if (aVar.f15272b != -1) {
                    aVar.f15272b = port;
                }
                return new c(aVar);
            }
            if (port == -1) {
                port = 8883;
            }
            if (socketFactory == null) {
                sSLSocketFactoryFactory = new SSLSocketFactoryFactory();
                Properties sSLProperties2 = mqttConnectOptions.getSSLProperties();
                if (sSLProperties2 != null) {
                    sSLSocketFactoryFactory.initialize(sSLProperties2, null);
                }
                socketFactory = sSLSocketFactoryFactory.createSocketFactory(null);
            } else {
                if (!(socketFactory instanceof SSLSocketFactory)) {
                    throw ExceptionHelper.createMqttException(32105);
                }
                sSLSocketFactoryFactory = null;
            }
            SSLNetworkModule sSLNetworkModule = new SSLNetworkModule((SSLSocketFactory) socketFactory, host, port, getClientId());
            sSLNetworkModule.setSSLhandshakeTimeout(mqttConnectOptions.getConnectionTimeout());
            sSLNetworkModule.setSSLHostnameVerifier(mqttConnectOptions.getSSLHostnameVerifier());
            if (sSLSocketFactoryFactory != null && (enabledCipherSuites = sSLSocketFactoryFactory.getEnabledCipherSuites(null)) != null) {
                sSLNetworkModule.setEnabledCiphers(enabledCipherSuites);
            }
            return sSLNetworkModule;
        } catch (URISyntaxException e12) {
            uRISyntaxException = e12;
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttAsyncClient, org.eclipse.paho.client.mqttv3.IMqttAsyncClient
    public IMqttToken connect(MqttConnectOptions mqttConnectOptions, Object obj, IMqttActionListener iMqttActionListener) throws MqttException {
        com.aliyun.alink.linksdk.channel.core.b.a.b("IoTMqttAsyncClient", "mqtt-paho connect start, userContext = [" + obj + "], callback = [" + iMqttActionListener + "], [ clientId = " + getClientId() + "]");
        try {
            return super.connect(mqttConnectOptions, obj, iMqttActionListener);
        } catch (MqttException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new MqttException(53301, e11);
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttAsyncClient
    public NetworkModule[] createNetworkModules(String str, MqttConnectOptions mqttConnectOptions) {
        String[] serverURIs = mqttConnectOptions.getServerURIs();
        if (serverURIs == null || serverURIs.length == 0) {
            serverURIs = new String[]{str};
        }
        NetworkModule[] networkModuleArr = new NetworkModule[serverURIs.length];
        for (int i3 = 0; i3 < serverURIs.length; i3++) {
            networkModuleArr[i3] = a(serverURIs[i3], mqttConnectOptions);
        }
        return networkModuleArr;
    }

    public e(String str, String str2, MqttClientPersistence mqttClientPersistence, MqttPingSender mqttPingSender) {
        super(str, str2, mqttClientPersistence, mqttPingSender);
    }

    private String a(String str) {
        int iIndexOf = str.indexOf(58);
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf(47);
        }
        if (iIndexOf == -1) {
            iIndexOf = str.length();
        }
        return str.substring(0, iIndexOf);
    }
}
