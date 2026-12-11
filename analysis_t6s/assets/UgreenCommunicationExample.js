/**
 * Ugreen 通信示例 - 展示如何在 React Native 中使用原生通信功能
 * 包括原生模块调用、事件监听、原生组件使用等
 */

import React, { useEffect, useState, useRef } from 'react';
import {
  View,
  Text,
  StyleSheet,
  TouchableOpacity,
  Alert,
  NativeModules,
  NativeEventEmitter,
  requireNativeComponent,
} from 'react-native';

// 获取原生模块
const { 
  UgreenNativeModule,
  UGRNHttpBridge,
  UGRNRTCXBridge,
  UGRNBluetoothBridge,
  UGRNNavigationBridge,
  UGRNNetBridge
} = NativeModules;

// 创建事件发射器
const ugreenEventEmitter = new NativeEventEmitter(UgreenNativeModule);
const httpEventEmitter = new NativeEventEmitter(UGRNHttpBridge);
const rtcxEventEmitter = new NativeEventEmitter(UGRNRTCXBridge);
const bluetoothEventEmitter = new NativeEventEmitter(UGRNBluetoothBridge);
const navigationEventEmitter = new NativeEventEmitter(UGRNNavigationBridge);
const netEventEmitter = new NativeEventEmitter(UGRNNetBridge);

// 获取原生组件
const UgreenNativeComponent = requireNativeComponent('UgreenNativeComponent');

const UgreenCommunicationExample = (props) => {
  // 从 Activity 传递的初始参数
  const {
    iotId = null,
    deviceId: initialDeviceId = null,
    deviceName = null,
    deviceType = null,
    userId = null,
    token = null,
  } = props || {};

  const [deviceInfo, setDeviceInfo] = useState(null);
  const [bluetoothState, setBluetoothState] = useState(null);
  const [connectionStatus, setConnectionStatus] = useState('disconnected');
  const [deviceId, setDeviceId] = useState(initialDeviceId || 'UGREEN_001');
  const [receivedData, setReceivedData] = useState('');
  
  // 新增状态管理
  const [httpResponse, setHttpResponse] = useState(null);
  const [iotData, setIotData] = useState(null);
  const [bluetoothData, setBluetoothData] = useState(null);
  const [navigationInfo, setNavigationInfo] = useState(null);
  const [rtcxInitialized, setRtcxInitialized] = useState(false);
  const [currentRoute, setCurrentRoute] = useState('home');
  const [netResponse, setNetResponse] = useState(null);
  const [supportedApis, setSupportedApis] = useState([]);
  
  
  // 原生组件引用
  const nativeComponentRef = useRef(null);

  useEffect(() => {
    // 初始化所有模块
    initializeAllModules();
    
    // 设置事件监听器
    setupEventListeners();
    
    // 获取设备信息
    getDeviceInfo();
    
    // 获取蓝牙状态
    getBluetoothState();

    // 清理函数
    return () => {
      // 移除事件监听器
      removeEventListeners();
    };
  }, []);

  const initializeAllModules = () => {
    // 初始化主模块
    UgreenNativeModule.initialize((result) => {
      console.log('UgreenNativeModule initialized:', result);
    });

    // 配置HTTP桥接器
    UGRNHttpBridge.configure('https://api.ugreen.com', 30000);
    console.log('UGRNHttpBridge configured');

    // UGRNRTCXBridge 现在自动初始化，无需手动调用
    console.log('UGRNRTCXBridge will auto-initialize');

    // 初始化蓝牙桥接器
    UGRNBluetoothBridge.initializeBluetooth();
    console.log('UGRNBluetoothBridge initialized');

    // 初始化导航桥接器
    UGRNNavigationBridge.initializeNavigation();
    console.log('UGRNNavigationBridge initialized');

    // 初始化网络桥接器
    UGRNNetBridge.initializeNetBridge();
    console.log('UGRNNetBridge initialized');
  };

  const setupEventListeners = () => {
    // 监听设备状态变化
    ugreenEventEmitter.addListener('deviceStatusChanged', (event) => {
      console.log('Device status changed:', event);
      setConnectionStatus(event.status);
      
      // 更新原生组件状态
      if (nativeComponentRef.current) {
        nativeComponentRef.current.sendStatusChangeEvent(event.status);
      }
    });

    // 监听蓝牙状态变化
    ugreenEventEmitter.addListener('bluetoothStateChanged', (event) => {
      console.log('Bluetooth state changed:', event);
      setBluetoothState(event);
    });

    // 监听数据接收
    ugreenEventEmitter.addListener('dataReceived', (event) => {
      console.log('Data received:', event);
      setReceivedData(event.data);
      
      // 更新原生组件数据
      if (nativeComponentRef.current) {
        nativeComponentRef.current.sendDataReceivedEvent(event.data);
      }
    });

    // 监听连接状态变化
    ugreenEventEmitter.addListener('connectionStateChanged', (event) => {
      console.log('Connection state changed:', event);
      setConnectionStatus(event.status);
    });

    // 监听错误事件
    ugreenEventEmitter.addListener('errorOccurred', (event) => {
      console.log('Error occurred:', event);
      Alert.alert('Error', event.errorMessage);
    });

    // ==================== HTTP 桥接器事件监听 ====================
    httpEventEmitter.addListener('http_response_event', (event) => {
      console.log('HTTP response event:', event);
      setHttpResponse(event);
    });

    // ==================== IoT SDK 桥接器事件监听 ====================
    rtcxEventEmitter.addListener('device_data_event', (event) => {
      console.log('IoT device data event:', event);
      setIotData(event);
    });

    // 监听RTCX初始化状态事件
    rtcxEventEmitter.addListener('device_status_event', (event) => {
      console.log('RTCX status event:', event);
      if (event.type === 'initialization') {
        setRtcxInitialized(event.success);
        if (event.success) {
          console.log('RTCX Bridge auto-initialized successfully');
        } else {
          console.log('RTCX Bridge auto-initialization failed:', event.message);
        }
      }
    });

    // ==================== 蓝牙桥接器事件监听 ====================
    bluetoothEventEmitter.addListener('bluetooth_data_event', (event) => {
      console.log('Bluetooth data event:', event);
      setBluetoothData(event);
    });

    bluetoothEventEmitter.addListener('bluetooth_state_event', (event) => {
      console.log('Bluetooth state event:', event);
      setBluetoothState(event);
    });

    // ==================== 导航桥接器事件监听 ====================
    navigationEventEmitter.addListener('navigation_changed_event', (event) => {
      console.log('Navigation changed event:', event);
      setNavigationInfo(event);
      setCurrentRoute(event.route);
    });

    navigationEventEmitter.addListener('navigation_error_event', (event) => {
      console.log('Navigation error event:', event);
      Alert.alert('Navigation Error', event.error);
    });

    // ==================== 网络桥接器事件监听 ====================
    netEventEmitter.addListener('net_response_event', (event) => {
      console.log('Net response event:', event);
      setNetResponse(event);
    });

    netEventEmitter.addListener('net_error_event', (event) => {
      console.log('Net error event:', event);
      Alert.alert('Network Error', event.error);
    });
  };

  const removeEventListeners = () => {
    ugreenEventEmitter.removeAllListeners('deviceStatusChanged');
    ugreenEventEmitter.removeAllListeners('bluetoothStateChanged');
    ugreenEventEmitter.removeAllListeners('dataReceived');
    ugreenEventEmitter.removeAllListeners('connectionStateChanged');
    ugreenEventEmitter.removeAllListeners('errorOccurred');
    
    // 移除所有桥接器事件监听器
    httpEventEmitter.removeAllListeners('http_response_event');
    rtcxEventEmitter.removeAllListeners('device_data_event');
    bluetoothEventEmitter.removeAllListeners('bluetooth_data_event');
    bluetoothEventEmitter.removeAllListeners('bluetooth_state_event');
    navigationEventEmitter.removeAllListeners('navigation_changed_event');
    navigationEventEmitter.removeAllListeners('navigation_error_event');
    netEventEmitter.removeAllListeners('net_response_event');
    netEventEmitter.removeAllListeners('net_error_event');
  };

  const getDeviceInfo = () => {
    UgreenNativeModule.getDeviceInfo((info) => {
      console.log('Device info:', info);
      setDeviceInfo(info);
    });
  };

  const getBluetoothState = () => {
    UgreenNativeModule.getBluetoothState((state) => {
      console.log('Bluetooth state:', state);
      setBluetoothState(state);
    });
  };

  const connectDevice = () => {
    UgreenNativeModule.connectDevice(deviceId, (result) => {
      console.log('Connect result:', result);
      if (result.success) {
        Alert.alert('Success', 'Device connected successfully');
        setConnectionStatus('connected');
      } else {
        Alert.alert('Error', result.error);
      }
    });
  };

  const disconnectDevice = () => {
    UgreenNativeModule.disconnectDevice(deviceId, (result) => {
      console.log('Disconnect result:', result);
      if (result.success) {
        Alert.alert('Success', 'Device disconnected successfully');
        setConnectionStatus('disconnected');
      } else {
        Alert.alert('Error', result.error);
      }
    });
  };

  const sendData = () => {
    const testData = `Test data from RN: ${new Date().toISOString()}`;
    UgreenNativeModule.sendDataToDevice(testData, (result) => {
      console.log('Send data result:', result);
      if (result.success) {
        Alert.alert('Success', 'Data sent successfully');
      } else {
        Alert.alert('Error', result.error);
      }
    });
  };

  const setDeviceParameter = () => {
    UgreenNativeModule.setDeviceParameter('mode', 'test', (result) => {
      console.log('Set parameter result:', result);
      if (result.success) {
        Alert.alert('Success', 'Parameter set successfully');
      } else {
        Alert.alert('Error', result.error);
      }
    });
  };

  const getDeviceParameter = () => {
    UgreenNativeModule.getDeviceParameter('mode', (result) => {
      console.log('Get parameter result:', result);
      if (result.success) {
        Alert.alert('Parameter Value', result.value);
      } else {
        Alert.alert('Error', result.error);
      }
    });
  };

  // ==================== HTTP 桥接器功能函数 ====================
  const testHttpRequest = () => {
    const testParams = { userId: '123', type: 'test' };
    const testHeaders = { 'Content-Type': 'application/json' };
    
    UGRNHttpBridge.request(
      'https://api.ugreen.com/test',
      'GET',
      testParams,
      testHeaders,
      (result) => {
        console.log('HTTP request success:', result);
        setHttpResponse(result);
        Alert.alert('HTTP Success', `Status: ${result.statusCode}`);
      },
      (error) => {
        console.log('HTTP request error:', error);
        Alert.alert('HTTP Error', error.error);
      }
    );
  };

  const testHttpPost = () => {
    const testData = { message: 'Hello from React Native', timestamp: Date.now() };
    const testHeaders = { 'Content-Type': 'application/json' };
    
    UGRNHttpBridge.request(
      'https://api.ugreen.com/data',
      'POST',
      testData,
      testHeaders,
      (result) => {
        console.log('HTTP POST success:', result);
        setHttpResponse(result);
        Alert.alert('HTTP POST Success', `Status: ${result.statusCode}`);
      },
      (error) => {
        console.log('HTTP POST error:', error);
        Alert.alert('HTTP POST Error', error.error);
      }
    );
  };

  // ==================== IoT SDK 桥接器功能函数 ====================
  const testIoTDataSend = () => {
    const testData = `IoT test data: ${new Date().toISOString()}`;
    
    UGRNRTCXBridge.sendData(
      testData,
      (result) => {
        console.log('IoT send data success:', result);
        setIotData(result);
        Alert.alert('IoT Success', 'Data sent to device successfully');
      },
      (error) => {
        console.log('IoT send data error:', error);
        Alert.alert('IoT Error', error.error);
      }
    );
  };

  const testIoTDataListener = () => {
    UGRNRTCXBridge.registerDataListener(
      'testModule',
      (result) => {
        console.log('IoT data listener success:', result);
        setIotData(result);
        Alert.alert('IoT Listener', 'Data listener registered successfully');
      },
      (error) => {
        console.log('IoT data listener error:', error);
        Alert.alert('IoT Listener Error', error.error);
      }
    );
  };

  const testIoTDeviceStatus = () => {
    UGRNRTCXBridge.getDeviceStatus(
      (result) => {
        console.log('IoT device status:', result);
        setIotData(result);
        Alert.alert('IoT Device Status', `Device: ${result.deviceId}, Status: ${result.status}, Initialized: ${result.initialized}`);
      },
      (error) => {
        console.log('IoT device status error:', error);
        Alert.alert('IoT Status Error', error.error);
      }
    );
  };

  const checkRTCXInitialization = () => {
    UGRNRTCXBridge.isInitialized(
      (result) => {
        console.log('RTCX initialization status:', result);
        setRtcxInitialized(result.initialized);
        Alert.alert('RTCX Status', `Initialized: ${result.initialized}, Connected: ${result.connected}`);
      },
      (error) => {
        console.error('RTCX initialization check error:', error);
        Alert.alert('RTCX Error', `Failed to check initialization: ${error.error}`);
      }
    );
  };

  // ==================== 蓝牙桥接器功能函数 ====================
  const testBluetoothConnect = () => {
    UGRNBluetoothBridge.connectDevice(
      deviceId,
      (result) => {
        console.log('Bluetooth connect success:', result);
        setBluetoothData(result);
        Alert.alert('Bluetooth Success', 'Device connected successfully');
      },
      (error) => {
        console.log('Bluetooth connect error:', error);
        Alert.alert('Bluetooth Error', error.error);
      }
    );
  };

  const testBluetoothDisconnect = () => {
    UGRNBluetoothBridge.disconnectDevice(
      deviceId,
      (result) => {
        console.log('Bluetooth disconnect success:', result);
        setBluetoothData(result);
        Alert.alert('Bluetooth Success', 'Device disconnected successfully');
      },
      (error) => {
        console.log('Bluetooth disconnect error:', error);
        Alert.alert('Bluetooth Error', error.error);
      }
    );
  };

  const testBluetoothSendData = () => {
    const testData = `Bluetooth test data: ${new Date().toISOString()}`;
    
    UGRNBluetoothBridge.sendData(
      testData,
      (result) => {
        console.log('Bluetooth send data success:', result);
        setBluetoothData(result);
        Alert.alert('Bluetooth Success', 'Data sent successfully');
      },
      (error) => {
        console.log('Bluetooth send data error:', error);
        Alert.alert('Bluetooth Error', error.error);
      }
    );
  };

  const testBluetoothReceiveData = () => {
    UGRNBluetoothBridge.receiveData(
      (result) => {
        console.log('Bluetooth receive data success:', result);
        setBluetoothData(result);
        Alert.alert('Bluetooth Success', 'Data received successfully');
      },
      (error) => {
        console.log('Bluetooth receive data error:', error);
        Alert.alert('Bluetooth Error', error.error);
      }
    );
  };

  const testBluetoothState = () => {
    UGRNBluetoothBridge.getBluetoothState(
      (result) => {
        console.log('Bluetooth state:', result);
        setBluetoothState(result);
        Alert.alert('Bluetooth State', `Enabled: ${result.enabled}, State: ${result.state}`);
      },
      (error) => {
        console.log('Bluetooth state error:', error);
        Alert.alert('Bluetooth State Error', error.error);
      }
    );
  };

  // ==================== 导航桥接器功能函数 ====================
  const testNavigationTo = (route) => {
    const testParams = { from: 'home', timestamp: Date.now() };
    
    UGRNNavigationBridge.navigateTo(
      route,
      testParams,
      (result) => {
        console.log('Navigation success:', result);
        setNavigationInfo(result);
        setCurrentRoute(route);
        Alert.alert('Navigation Success', `Navigated to ${route}`);
      },
      (error) => {
        console.log('Navigation error:', error);
        Alert.alert('Navigation Error', error.error);
      }
    );
  };

  const testNavigationBack = () => {
    UGRNNavigationBridge.goBack(
      (result) => {
        console.log('Navigation back success:', result);
        setNavigationInfo(result);
        Alert.alert('Navigation Success', 'Navigated back successfully');
      },
      (error) => {
        console.log('Navigation back error:', error);
        Alert.alert('Navigation Error', error.error);
      }
    );
  };

  const testGetCurrentRoute = () => {
    UGRNNavigationBridge.getCurrentRoute(
      (result) => {
        console.log('Current route:', result);
        setCurrentRoute(result.route);
        Alert.alert('Current Route', result.route);
      },
      (error) => {
        console.log('Get current route error:', error);
        Alert.alert('Navigation Error', error.error);
      }
    );
  };

  const testResetNavigation = () => {
    UGRNNavigationBridge.resetNavigation(
      (result) => {
        console.log('Reset navigation success:', result);
        setNavigationInfo(result);
        setCurrentRoute('home');
        Alert.alert('Navigation Success', 'Navigation stack reset successfully');
      },
      (error) => {
        console.log('Reset navigation error:', error);
        Alert.alert('Navigation Error', error.error);
      }
    );
  };

  const testRegisterRouteListener = () => {
    UGRNNavigationBridge.registerRouteListener(
      'testListener',
      (result) => {
        console.log('Route listener registered:', result);
        Alert.alert('Navigation Success', 'Route listener registered successfully');
      },
      (error) => {
        console.log('Route listener error:', error);
        Alert.alert('Navigation Error', error.error);
      }
    );
  };

  // ==================== 网络桥接器功能函数 ====================
  
  /**
   * 配置网络客户端
   */
  const testConfigureNetClient = () => {
    const headers = {
      'Content-Type': 'application/json',
      'User-Agent': 'UgreenRN/1.0.0'
    };
    
    UGRNNetBridge.configureNetClient(
      'https://api.ugreen.com',
      headers,
      true, // enableLogging
      (result) => {
        console.log('Net client configured:', result);
        setNetResponse(result);
        Alert.alert('Network Success', 'Network client configured successfully');
      },
      (error) => {
        console.log('Net client configuration error:', error);
        Alert.alert('Network Error', error.error);
      }
    );
  };

  /**
   * 获取环境信息
   */
  const testGetEnvInfo = () => {
    UGRNNetBridge.makeApiRequest(
      'getEnvInfo',
      null,
      (result) => {
        console.log('Get env info success:', result);
        setNetResponse(result);
        Alert.alert('Network Success', 'Environment info retrieved successfully');
      },
      (error) => {
        console.log('Get env info error:', error);
        Alert.alert('Network Error', error.error);
      }
    );
  };

  /**
   * 获取国家列表
   */
  const testGetCountryList = () => {
    UGRNNetBridge.makeApiRequest(
      'getCountryList',
      null,
      (result) => {
        console.log('Get country list success:', result);
        setNetResponse(result);
        Alert.alert('Network Success', 'Country list retrieved successfully');
      },
      (error) => {
        console.log('Get country list error:', error);
        Alert.alert('Network Error', error.error);
      }
    );
  };

  /**
   * 获取产品列表
   */
  const testGetProducts = () => {
    UGRNNetBridge.makeApiRequest(
      'getProducts',
      null,
      (result) => {
        console.log('Get products success:', result);
        setNetResponse(result);
        Alert.alert('Network Success', 'Products retrieved successfully');
      },
      (error) => {
        console.log('Get products error:', error);
        Alert.alert('Network Error', error.error);
      }
    );
  };

  /**
   * 获取用户信息
   */
  const testGetUserInfo = () => {
    UGRNNetBridge.makeApiRequest(
      'getUserInfo',
      null,
      (result) => {
        console.log('Get user info success:', result);
        setNetResponse(result);
        Alert.alert('Network Success', 'User info retrieved successfully');
      },
      (error) => {
        console.log('Get user info error:', error);
        Alert.alert('Network Error', error.error);
      }
    );
  };

  /**
   * 手机号密码登录
   */
  const testMobilePasswordLogin = () => {
    const loginParams = {
      mobile: '+1234567890',
      password: 'testPassword123'
    };
    
    UGRNNetBridge.makeApiRequest(
      'mobilePasswordLogin',
      loginParams,
      (result) => {
        console.log('Mobile password login success:', result);
        setNetResponse(result);
        Alert.alert('Network Success', 'Login successful');
      },
      (error) => {
        console.log('Mobile password login error:', error);
        Alert.alert('Network Error', error.error);
      }
    );
  };

  /**
   * 邮箱密码登录
   */
  const testEmailPasswordLogin = () => {
    const loginParams = {
      email: 'test@ugreen.com',
      password: 'testPassword123'
    };
    
    UGRNNetBridge.makeApiRequest(
      'emailPasswordLogin',
      loginParams,
      (result) => {
        console.log('Email password login success:', result);
        setNetResponse(result);
        Alert.alert('Network Success', 'Login successful');
      },
      (error) => {
        console.log('Email password login error:', error);
        Alert.alert('Network Error', error.error);
      }
    );
  };

  /**
   * 用户登出
   */
  const testUserLogout = () => {
    UGRNNetBridge.makeApiRequest(
      'userLogout',
      null,
      (result) => {
        console.log('User logout success:', result);
        setNetResponse(result);
        Alert.alert('Network Success', 'Logout successful');
      },
      (error) => {
        console.log('User logout error:', error);
        Alert.alert('Network Error', error.error);
      }
    );
  };

  /**
   * 版本检查升级
   */
  const testVersionCheckUpgrade = () => {
    const versionParams = {
      versionName: '1.0.0',
      versionCode: 1,
      platform: 'android'
    };
    
    UGRNNetBridge.makeApiRequest(
      'versionCheckUpgrade',
      versionParams,
      (result) => {
        console.log('Version check upgrade success:', result);
        setNetResponse(result);
        Alert.alert('Network Success', 'Version check completed');
      },
      (error) => {
        console.log('Version check upgrade error:', error);
        Alert.alert('Network Error', error.error);
      }
    );
  };

  /**
   * 获取上传URL
   */
  const testGetUploadUrl = () => {
    const uploadParams = {
      fileName: 'test_image.jpg'
    };
    
    UGRNNetBridge.makeApiRequest(
      'getUploadUrl',
      uploadParams,
      (result) => {
        console.log('Get upload URL success:', result);
        setNetResponse(result);
        Alert.alert('Network Success', 'Upload URL retrieved successfully');
      },
      (error) => {
        console.log('Get upload URL error:', error);
        Alert.alert('Network Error', error.error);
      }
    );
  };

  /**
   * 获取支持的API列表
   */
  const testGetSupportedApis = () => {
    UGRNNetBridge.getSupportedApis(
      (result) => {
        console.log('Get supported APIs success:', result);
        setSupportedApis(result.apis || []);
        Alert.alert('Network Success', `Found ${result.apis?.length || 0} supported APIs`);
      },
      (error) => {
        console.log('Get supported APIs error:', error);
        Alert.alert('Network Error', error.error);
      }
    );
  };

  // 原生组件事件处理
  const onNativeComponentPress = (event) => {
    console.log('Native component pressed:', event.nativeEvent);
    Alert.alert('Native Component', 'Component pressed!');
  };

  const onNativeComponentLongPress = (event) => {
    console.log('Native component long pressed:', event.nativeEvent);
    Alert.alert('Native Component', 'Component long pressed!');
  };

  const onNativeComponentStatusChange = (event) => {
    console.log('Native component status changed:', event.nativeEvent);
    setConnectionStatus(event.nativeEvent.newStatus);
  };

  const onNativeComponentDataReceived = (event) => {
    console.log('Native component data received:', event.nativeEvent);
    setReceivedData(event.nativeEvent.data);
  };

  return (
    <View style={styles.container}>
      <Text style={styles.title}>Ugreen Communication Example</Text>
      
      {/* 从 Activity 传递的初始参数显示 */}
      {(iotId || initialDeviceId || deviceName || deviceType || userId || token) && (
        <View style={styles.infoSection}>
          <Text style={styles.sectionTitle}>Initial Parameters from Activity</Text>
          {iotId && <Text>IoT ID: {iotId}</Text>}
          {initialDeviceId && <Text>Device ID: {initialDeviceId}</Text>}
          {deviceName && <Text>Device Name: {deviceName}</Text>}
          {deviceType && <Text>Device Type: {deviceType}</Text>}
          {userId && <Text>User ID: {userId}</Text>}
          {token && <Text>Token: {token.substring(0, 20)}...</Text>}
        </View>
      )}
      
      
      {/* 设备信息显示 */}
      {deviceInfo && (
        <View style={styles.infoSection}>
          <Text style={styles.sectionTitle}>Device Information</Text>
          <Text>Device: {deviceInfo.deviceName}</Text>
          <Text>OS: {deviceInfo.osVersion}</Text>
          <Text>SDK: {deviceInfo.sdkVersion}</Text>
        </View>
      )}

      {/* 蓝牙状态显示 */}
      {bluetoothState && (
        <View style={styles.infoSection}>
          <Text style={styles.sectionTitle}>Bluetooth State</Text>
          <Text>Enabled: {bluetoothState.enabled ? 'Yes' : 'No'}</Text>
          <Text>State: {bluetoothState.state}</Text>
          <Text>Device: {bluetoothState.deviceName}</Text>
        </View>
      )}

      {/* 连接状态 */}
      <View style={styles.infoSection}>
        <Text style={styles.sectionTitle}>Connection Status</Text>
        <Text>Status: {connectionStatus}</Text>
        <Text>Device ID: {deviceId}</Text>
      </View>

      {/* 接收到的数据 */}
      {receivedData && (
        <View style={styles.infoSection}>
          <Text style={styles.sectionTitle}>Received Data</Text>
          <Text>{receivedData}</Text>
        </View>
      )}

      {/* HTTP 响应数据 */}
      {httpResponse && (
        <View style={styles.infoSection}>
          <Text style={styles.sectionTitle}>HTTP Response</Text>
          <Text>Status: {httpResponse.statusCode}</Text>
          <Text>Response: {httpResponse.response}</Text>
        </View>
      )}

      {/* IoT 数据 */}
      {iotData && (
        <View style={styles.infoSection}>
          <Text style={styles.sectionTitle}>IoT Data</Text>
          <Text>Device: {iotData.deviceId}</Text>
          <Text>Data: {iotData.data}</Text>
          <Text>Type: {iotData.type}</Text>
        </View>
      )}

      {/* RTCX 初始化状态 */}
      <View style={styles.infoSection}>
        <Text style={styles.sectionTitle}>RTCX Bridge Status</Text>
        <Text>Auto-initialized: {rtcxInitialized ? 'Yes' : 'No'}</Text>
        <Text>Status: {rtcxInitialized ? 'Ready' : 'Initializing...'}</Text>
      </View>

      {/* 蓝牙数据 */}
      {bluetoothData && (
        <View style={styles.infoSection}>
          <Text style={styles.sectionTitle}>Bluetooth Data</Text>
          <Text>Device: {bluetoothData.deviceId}</Text>
          <Text>Data: {bluetoothData.data}</Text>
          <Text>Type: {bluetoothData.type}</Text>
        </View>
      )}

      {/* 导航信息 */}
      {navigationInfo && (
        <View style={styles.infoSection}>
          <Text style={styles.sectionTitle}>Navigation Info</Text>
          <Text>Current Route: {currentRoute}</Text>
          <Text>From: {navigationInfo.from}</Text>
          <Text>Timestamp: {navigationInfo.timestamp}</Text>
        </View>
      )}

      {/* 网络响应数据 */}
      {netResponse && (
        <View style={styles.infoSection}>
          <Text style={styles.sectionTitle}>Network Response</Text>
          <Text>Success: {netResponse.success ? 'Yes' : 'No'}</Text>
          <Text>Message: {netResponse.message}</Text>
          <Text>Data: {JSON.stringify(netResponse.data)}</Text>
        </View>
      )}

      {/* 支持的API列表 */}
      {supportedApis.length > 0 && (
        <View style={styles.infoSection}>
          <Text style={styles.sectionTitle}>Supported APIs ({supportedApis.length})</Text>
          {supportedApis.map((api, index) => (
            <Text key={index} style={styles.apiItem}>• {api}</Text>
          ))}
        </View>
      )}

      {/* 控制按钮 */}
      <View style={styles.buttonContainer}>
        <TouchableOpacity style={styles.button} onPress={connectDevice}>
          <Text style={styles.buttonText}>Connect Device</Text>
        </TouchableOpacity>
        
        <TouchableOpacity style={styles.button} onPress={disconnectDevice}>
          <Text style={styles.buttonText}>Disconnect Device</Text>
        </TouchableOpacity>
        
        <TouchableOpacity style={styles.button} onPress={sendData}>
          <Text style={styles.buttonText}>Send Data</Text>
        </TouchableOpacity>
        
        <TouchableOpacity style={styles.button} onPress={setDeviceParameter}>
          <Text style={styles.buttonText}>Set Parameter</Text>
        </TouchableOpacity>
        
        <TouchableOpacity style={styles.button} onPress={getDeviceParameter}>
          <Text style={styles.buttonText}>Get Parameter</Text>
        </TouchableOpacity>
      </View>

      {/* HTTP 桥接器按钮 */}
      <View style={styles.sectionContainer}>
        <Text style={styles.sectionTitle}>HTTP Bridge</Text>
        <View style={styles.buttonContainer}>
          <TouchableOpacity style={[styles.button, styles.httpButton]} onPress={testHttpRequest}>
            <Text style={styles.buttonText}>HTTP GET</Text>
          </TouchableOpacity>
          
          <TouchableOpacity style={[styles.button, styles.httpButton]} onPress={testHttpPost}>
            <Text style={styles.buttonText}>HTTP POST</Text>
          </TouchableOpacity>
        </View>
      </View>

      {/* IoT SDK 桥接器按钮 */}
      <View style={styles.sectionContainer}>
        <Text style={styles.sectionTitle}>IoT SDK Bridge</Text>
        <View style={styles.buttonContainer}>
          <TouchableOpacity style={[styles.button, styles.iotButton]} onPress={testIoTDataSend}>
            <Text style={styles.buttonText}>Send IoT Data</Text>
          </TouchableOpacity>
          
          <TouchableOpacity style={[styles.button, styles.iotButton]} onPress={testIoTDataListener}>
            <Text style={styles.buttonText}>Register Listener</Text>
          </TouchableOpacity>
          
          <TouchableOpacity style={[styles.button, styles.iotButton]} onPress={testIoTDeviceStatus}>
            <Text style={styles.buttonText}>Device Status</Text>
          </TouchableOpacity>
          
          <TouchableOpacity style={[styles.button, styles.iotButton]} onPress={checkRTCXInitialization}>
            <Text style={styles.buttonText}>Check Init Status</Text>
          </TouchableOpacity>
        </View>
      </View>

      {/* 蓝牙桥接器按钮 */}
      <View style={styles.sectionContainer}>
        <Text style={styles.sectionTitle}>Bluetooth Bridge</Text>
        <View style={styles.buttonContainer}>
          <TouchableOpacity style={[styles.button, styles.bluetoothButton]} onPress={testBluetoothConnect}>
            <Text style={styles.buttonText}>Connect</Text>
          </TouchableOpacity>
          
          <TouchableOpacity style={[styles.button, styles.bluetoothButton]} onPress={testBluetoothDisconnect}>
            <Text style={styles.buttonText}>Disconnect</Text>
          </TouchableOpacity>
          
          <TouchableOpacity style={[styles.button, styles.bluetoothButton]} onPress={testBluetoothSendData}>
            <Text style={styles.buttonText}>Send Data</Text>
          </TouchableOpacity>
          
          <TouchableOpacity style={[styles.button, styles.bluetoothButton]} onPress={testBluetoothReceiveData}>
            <Text style={styles.buttonText}>Receive Data</Text>
          </TouchableOpacity>
          
          <TouchableOpacity style={[styles.button, styles.bluetoothButton]} onPress={testBluetoothState}>
            <Text style={styles.buttonText}>Get State</Text>
          </TouchableOpacity>
        </View>
      </View>

      {/* 导航桥接器按钮 */}
      <View style={styles.sectionContainer}>
        <Text style={styles.sectionTitle}>Navigation Bridge</Text>
        <View style={styles.buttonContainer}>
          <TouchableOpacity style={[styles.button, styles.navigationButton]} onPress={() => testNavigationTo('profile')}>
            <Text style={styles.buttonText}>To Profile</Text>
          </TouchableOpacity>
          
          <TouchableOpacity style={[styles.button, styles.navigationButton]} onPress={() => testNavigationTo('settings')}>
            <Text style={styles.buttonText}>To Settings</Text>
          </TouchableOpacity>
          
          <TouchableOpacity style={[styles.button, styles.navigationButton]} onPress={testNavigationBack}>
            <Text style={styles.buttonText}>Go Back</Text>
          </TouchableOpacity>
          
          <TouchableOpacity style={[styles.button, styles.navigationButton]} onPress={testGetCurrentRoute}>
            <Text style={styles.buttonText}>Current Route</Text>
          </TouchableOpacity>
          
          <TouchableOpacity style={[styles.button, styles.navigationButton]} onPress={testResetNavigation}>
            <Text style={styles.buttonText}>Reset Navigation</Text>
          </TouchableOpacity>
          
          <TouchableOpacity style={[styles.button, styles.navigationButton]} onPress={testRegisterRouteListener}>
            <Text style={styles.buttonText}>Register Listener</Text>
          </TouchableOpacity>
        </View>
      </View>

      {/* 原生组件 */}
      <View style={styles.nativeComponentContainer}>
        <Text style={styles.sectionTitle}>Native Component</Text>
        <UgreenNativeComponent
          ref={nativeComponentRef}
          style={styles.nativeComponent}
          text="Ugreen Native Component"
          textColor="#FFFFFF"
          backgroundColor="#007AFF"
          fontSize={16}
          clickable={true}
          deviceId={deviceId}
          deviceStatus={connectionStatus}
          onPress={onNativeComponentPress}
          onLongPress={onNativeComponentLongPress}
          onStatusChange={onNativeComponentStatusChange}
          onDataReceived={onNativeComponentDataReceived}
        />
      </View>
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    padding: 20,
    backgroundColor: '#F5F5F5',
  },
  title: {
    fontSize: 24,
    fontWeight: 'bold',
    textAlign: 'center',
    marginBottom: 20,
    color: '#333',
  },
  infoSection: {
    backgroundColor: '#FFFFFF',
    padding: 15,
    marginBottom: 15,
    borderRadius: 8,
    shadowColor: '#000',
    shadowOffset: { width: 0, height: 2 },
    shadowOpacity: 0.1,
    shadowRadius: 4,
    elevation: 3,
  },
  sectionTitle: {
    fontSize: 18,
    fontWeight: 'bold',
    marginBottom: 10,
    color: '#333',
  },
  sectionContainer: {
    backgroundColor: '#FFFFFF',
    padding: 15,
    marginBottom: 15,
    borderRadius: 8,
    shadowColor: '#000',
    shadowOffset: { width: 0, height: 2 },
    shadowOpacity: 0.1,
    shadowRadius: 4,
    elevation: 3,
  },
  buttonContainer: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    justifyContent: 'space-between',
    marginBottom: 20,
  },
  button: {
    backgroundColor: '#007AFF',
    padding: 12,
    borderRadius: 8,
    marginBottom: 10,
    minWidth: '45%',
  },
  httpButton: {
    backgroundColor: '#28A745',
  },
  iotButton: {
    backgroundColor: '#FF6B35',
  },
  bluetoothButton: {
    backgroundColor: '#6F42C1',
  },
  navigationButton: {
    backgroundColor: '#20C997',
  },
  buttonText: {
    color: '#FFFFFF',
    textAlign: 'center',
    fontWeight: 'bold',
    fontSize: 12,
  },
  nativeComponentContainer: {
    backgroundColor: '#FFFFFF',
    padding: 15,
    borderRadius: 8,
    shadowColor: '#000',
    shadowOffset: { width: 0, height: 2 },
    shadowOpacity: 0.1,
    shadowRadius: 4,
    elevation: 3,
  },
  nativeComponent: {
    height: 100,
    borderRadius: 8,
    justifyContent: 'center',
    alignItems: 'center',
  },
});

export default UgreenCommunicationExample;
