/**
 * 中文 (简体) 语言包
 * 亚太科技设备管理系统 - UI 中文化
 */

export const zhCN = {
  // ========== 通用术语 ==========
  common: {
    loading: '加载中...',
    saving: '保存中...',
    deleting: '删除中...',
    uploading: '上传中...',
    downloading: '下载中...',
    building: '构建中...',
    processing: '处理中...',
    searching: '搜索中...',
    refreshing: '刷新中...',
    
    submit: '提交',
    save: '保存',
    cancel: '取消',
    confirm: '确认',
    delete: '删除',
    edit: '编辑',
    create: '创建',
    update: '更新',
    reset: '重置',
    refresh: '刷新',
    search: '搜索',
    filter: '筛选',
    clear: '清除',
    close: '关闭',
    back: '返回',
    next: '下一步',
    previous: '上一步',
    finish: '完成',
    
    success: '成功',
    error: '错误',
    warning: '警告',
    info: '信息',
    
    yes: '是',
    no: '否',
    ok: '确定',
    
    enable: '启用',
    disable: '禁用',
    enabled: '已启用',
    disabled: '已禁用',
    
    online: '在线',
    offline: '离线',
    
    all: '全部',
    none: '无',
    
    unknown: '未知',
    unavailable: '不可用',
    
    actions: '操作',
    status: '状态',
    type: '类型',
    name: '名称',
    description: '描述',
    time: '时间',
    date: '日期',
    size: '大小',
  },
  
  // ========== 导航菜单 ==========
  nav: {
    dashboard: '仪表板',
    devices: '设备管理',
    users: '用户管理',
    builder: 'APK 构建',
    settings: '系统设置',
    logs: '日志查询',
    
    // 设备子菜单
    deviceInfo: '设备信息',
    sms: '短信管理',
    calls: '通话记录',
    contacts: '联系人',
    gps: '定位追踪',
    camera: '相机控制',
    mic: '麦克风',
    files: '文件管理',
    wifi: 'WiFi 设定',
    clipboard: '剪贴簿',
    notifications: '通知管理',
    permissions: '权限管理',
    apps: '应用程序',
    liuma: '亚太科技',
    screen: '屏幕控制',
    hvnc: '隐形监控',
    keylogger: '键盘记录',
    proxy: '代理设定',
    shell: '终端机',
    downloads: '下载管理',
    
    // 快捷操作
    buildApk: '构建 APK',
    viewLogs: '查看日志',
  },
  
  // ========== 页面标题和描述 ==========
  pages: {
    dashboard: {
      title: '仪表板',
      greeting: {
        morning: '早安',
        afternoon: '午安',
        evening: '晚安',
      },
      welcome: '欢迎回到亚太科技设备管理系统，查看您的设备状态和系统概览。',
      refreshData: '刷新数据',
    },
    
    devices: {
      title: '设备管理',
      description: '查看和管理所有已连接的设备。',
      searchPlaceholder: '搜索设备...',
      noDevices: '未找到设备',
      noDevicesMatch: '没有设备匹配您的搜索',
      noDevicesConnect: '设备连接后将显示在此处',
      tryDifferentSearch: '尝试使用不同的搜索词',
    },
    
    users: {
      title: '用户管理',
      description: '管理账户、角色和权限',
      addUser: '添加用户',
      searchPlaceholder: '搜索用户...',
      noUsers: '未找到用户',
      noUsersFound: '未找到用户',
      tryDifferentSearch: '尝试使用不同的搜索',
      createFirstUser: '创建您的第一个用户以开始',
    },
    
    builder: {
      title: 'APK 构建器',
      description: '配置并构建自定义 APK 文件',
    },
    
    settings: {
      title: '设置',
      description: '管理您的账户信息',
    },
    
    logs: {
      title: '日志查询',
      description: '查看系统日志记录',
    },
  },
  
  // ========== 仪表板 ==========
  dashboard: {
    stats: {
      totalDevices: '设备总数',
      online: '在线',
      offline: '离线',
      totalUsers: '用户总数',
      admins: '管理员',
      uptime: '运行时间',
    },
    systemStatus: '系统状态',
    activeConnections: '活跃连接',
    memoryUsage: '内存使用',
    runningNormal: '运行正常',
    quickActions: '快捷操作',
    deviceManagement: '设备管理',
    viewManageDevices: '查看和管理所有已连接的设备',
  },
  
  // ========== 设备管理 ==========
  devices: {
    tabs: {
      all: '全部',
      online: '在线',
      offline: '离线',
    },
    table: {
      device: '设备',
      location: '位置',
      ipAddress: 'IP 地址',
      lastSeen: '最后在线',
      status: '状态',
      actions: '操作',
    },
    deleteConfirm: '您确定要删除此设备吗？',
    deviceModel: '设备型号',
    deviceBrand: '设备品牌',
    deviceVersion: '系统版本',
  },
  
  // ========== 用户管理 ==========
  users: {
    roles: {
      admin: '管理员',
      user: '普通用户',
    },
    badges: {
      you: '您',
      primary: '主要账户',
    },
    buttons: {
      edit: '编辑',
      permissions: '权限',
      resetPassword: '重置密码',
      delete: '删除',
    },
    fields: {
      username: '用户名',
      email: '邮箱',
      password: '密码',
      role: '角色',
      permissions: '权限',
      lastLogin: '最后登录',
      createdAt: '创建时间',
    },
    dialogs: {
      createUser: {
        title: '创建新用户',
        description: '向系统添加新用户账户',
      },
      editUser: {
        title: '编辑用户',
        description: '更新用户账户详情',
      },
      resetPassword: {
        title: '重置密码',
        description: '为 {username} 设置新密码',
        newPassword: '新密码',
        enterNewPassword: '输入新密码',
      },
      permissions: {
        title: '权限',
        description: '为 {username} 切换权限。更改将在保存后生效。',
      },
    },
    deleteConfirm: '您确定要删除此用户吗？',
    permissions: {
      sections: {
        deviceFeatures: '设备功能',
        system: '系统',
      },
    },
  },
  
  // ========== 设置 ==========
  settings: {
    profile: {
      title: '个人资料',
      description: '更新您的账户信息',
      username: '用户名',
      email: '邮箱',
      saveProfile: '保存资料',
      saving: '保存中...',
      savedSuccessfully: '个人资料更新成功',
      failedToUpdate: '更新个人资料失败',
    },
    changePassword: {
      title: '修改密码',
      description: '更新您的账户密码',
      currentPassword: '当前密码',
      newPassword: '新密码',
      confirmNewPassword: '确认新密码',
      enterCurrentPassword: '输入当前密码',
      enterNewPassword: '输入新密码',
      confirmPassword: '确认密码',
      changePassword: '修改密码',
      changing: '修改中...',
      changedSuccessfully: '密码修改成功',
      passwordsDoNotMatch: '密码不匹配',
      passwordMinLength: '密码至少需要 6 个字符',
      failedToChange: '修改密码失败',
    },
  },
  
  // ========== APK 构建器 ==========
  builder: {
    configuration: '配置',
    serverUrl: '服务器地址',
    homePageUrl: '主页地址',
    appName: '应用名称',
    packageName: '包名',
    appIcon: '应用图标',
    dragDropIcon: '拖拽图标文件到此处',
    orClickToUpload: '或点击上传',
    supportedFormats: '支持 PNG、JPEG、WebP 格式',
    removeIcon: '移除图标',
    buildApk: '构建 APK',
    building: '构建中...',
    cancelBuild: '取消构建',
    downloadApk: '下载 APK',
    downloading: '下载中...',
    buildComplete: '构建完成',
    buildFailed: '构建失败',
    buildCancelled: '构建已取消',
    startNewBuild: '开始新的构建',
    steps: {
      checking: '检查前置条件',
      decompiling: '反编译 APK',
      patching: '修补配置',
      building: '重建 APK',
      signing: '签名 APK',
    },
    progress: {
      preparing: '准备构建...',
      connecting: '连接到服务器...',
      uploading: '上传配置...',
      completed: '构建完成！',
      failed: '构建失败',
    },
    validation: {
      appNameRequired: '应用名称为必填项',
      appNameTooLong: '应用名称不能超过 {max} 个字符',
      packageNameRequired: '包名为必填项',
      packageNameInvalid: '包名格式不正确',
      serverUrlRequired: '服务器地址为必填项',
      iconTooLarge: '图标文件大小不能超过 1MB',
    },
  },
  
  // ========== 设备功能页面 ==========
  device: {
    notFound: '设备不存在',
    backToList: '返回设备列表',
    loading: '加载设备信息...',
    offline: '设备离线',
    offlineMessage: '设备当前离线，部分功能可能无法使用',
    
    // 设备信息
    info: {
      title: '设备信息',
      model: '型号',
      brand: '品牌',
      version: '版本',
      sdkVersion: 'SDK 版本',
      battery: '电池',
      level: '电量',
      charging: '充电中',
      discharging: '未充电',
      health: '健康状态',
      memory: '内存',
      total: '总计',
      used: '已用',
      free: '可用',
      storage: '存储',
      network: '网络',
      carrier: '运营商',
      screen: '屏幕',
      resolution: '分辨率',
      density: '密度',
      phone: '电话',
      imei: 'IMEI',
      number: '号码',
    },
    
    // 短信
    sms: {
      title: '短信管理',
      refresh: '刷新短信',
      send: '发送短信',
      delete: '删除短信',
      phoneNumber: '电话号码',
      message: '消息内容',
      sendMessage: '发送消息',
      sending: '发送中...',
      types: {
        all: '全部',
        received: '已接收',
        sent: '已发送',
      },
      typeLabels: {
        1: '接收',
        2: '发送',
      },
    },
    
    // 通话记录
    calls: {
      title: '通话记录',
      refresh: '刷新通话记录',
      types: {
        all: '全部',
        incoming: '来电',
        outgoing: '去电',
        missed: '未接',
      },
      typeLabels: {
        1: '来电',
        2: '去电',
        3: '未接',
      },
      duration: '时长',
      seconds: '秒',
    },
    
    // 联系人
    contacts: {
      title: '联系人',
      refresh: '刷新联系人',
      add: '添加联系人',
      delete: '删除联系人',
      name: '姓名',
      phoneNumber: '电话号码',
      type: '类型',
      addContact: '添加联系人',
      adding: '添加中...',
    },
    
    // GPS
    gps: {
      title: '定位追踪',
      refresh: '刷新位置',
      startTracking: '开始追踪',
      stopTracking: '停止追踪',
      starting: '启动中...',
      stopping: '停止中...',
      interval: '更新间隔',
      seconds: '秒',
      set: '设置',
      setting: '设置中...',
      coordinates: '坐标',
      latitude: '纬度',
      longitude: '经度',
      accuracy: '精度',
      speed: '速度',
      provider: '提供者',
      time: '时间',
      meters: '米',
      kmh: '公里/小时',
      locateOnMap: '在地图上定位',
    },
    
    // 相机
    camera: {
      title: '相机控制',
      refresh: '刷新相机',
      takePhoto: '拍照',
      taking: '拍照中...',
      selectCamera: '选择相机',
      front: '前置',
      back: '后置',
    },
    
    // 麦克风
    mic: {
      title: '麦克风',
      refresh: '刷新录音',
      record: '录制音频',
      stop: '停止录制',
      recording: '录制中...',
      duration: '时长',
      download: '下载录音',
      delete: '删除录音',
    },
    
    // 文件管理
    files: {
      title: '文件管理',
      refresh: '刷新文件',
      upload: '上传文件',
      uploadFile: '上传文件',
      uploading: '上传中...',
      download: '下载',
      delete: '删除',
      creating: '创建中...',
      newFolder: '新建文件夹',
      folderName: '文件夹名称',
      createFolder: '创建文件夹',
      deleteConfirm: '您确定要删除此文件吗？',
      goToParent: '返回上级',
      path: '路径',
      size: '大小',
      modified: '修改时间',
    },
    
    // WiFi
    wifi: {
      title: 'WiFi 设定',
      refresh: '刷新网络',
      ssid: '网络名称',
      bssid: 'MAC 地址',
      security: '安全类型',
      signal: '信号强度',
      frequency: '频率',
    },
    
    // 剪贴簿
    clipboard: {
      title: '剪贴簿',
      refresh: '刷新剪贴簿',
      copy: '复制',
      delete: '删除',
      content: '内容',
      length: '长度',
      characters: '字符',
      time: '时间',
    },
    
    // 通知
    notifications: {
      title: '通知管理',
      refresh: '刷新通知',
      status: '状态',
      enabled: '已启用',
      disabled: '已禁用',
      connected: '已连接',
      disconnected: '未连接',
      enableListener: '启用监听器',
      enabling: '启用中...',
      appName: '应用名称',
      notificationTitle: '标题',
      content: '内容',
      time: '时间',
    },
    
    // 权限
    permissions: {
      title: '权限管理',
      refresh: '刷新权限',
      permission: '权限',
      status: '状态',
      allowed: '允许',
      denied: '拒绝',
    },
    
    // 应用程序
    apps: {
      title: '应用程序',
      refresh: '刷新应用',
      uninstall: '卸载',
      uninstalling: '卸载中...',
      open: '打开',
      opening: '打开中...',
      name: '名称',
      package: '包名',
      type: '类型',
      systemApp: '系统应用',
      userApp: '用户应用',
      filter: {
        all: '全部',
        system: '系统',
        user: '用户',
      },
    },
    
    // 亚太科技
    liuma: {
      title: '亚太科技管理',
      refresh: '刷新状态',
      hideIcon: '隐藏图标',
      showIcon: '显示图标',
      hiding: '隐藏中...',
      showing: '显示中...',
      status: '状态',
      hidden: '已隐藏',
      visible: '可见',
    },
    
    // 屏幕控制
    screen: {
      title: '屏幕控制',
      connect: '连接',
      disconnect: '断开',
      connecting: '连接中...',
      fullscreen: '全屏',
      screenshot: '截图',
      quality: '质量',
      low: '低',
      medium: '中',
      high: '高',
      fps: '帧率',
    },
    
    // HVNC
    hvnc: {
      title: '隐形监控',
      connect: '连接',
      disconnect: '断开',
      connecting: '连接中...',
      status: '状态',
      waiting: '等待连接...',
      connected: '已连接',
      disconnected: '未连接',
      openInBrowser: '在浏览器中打开',
    },
    
    // 键盘记录
    keylogger: {
      title: '键盘记录',
      refresh: '刷新记录',
      clear: '清除记录',
      clearing: '清除中...',
      export: '导出记录',
      exporting: '导出中...',
      filter: {
        all: '全部',
        live: '实时',
        offline: '离线',
        history: '历史',
      },
      eventType: '事件类型',
      package: '应用包名',
      class: '类名',
      text: '文本',
      content: '内容',
      time: '时间',
    },
    
    // 代理
    proxy: {
      title: '代理设定',
      refresh: '刷新状态',
      start: '启动代理',
      stop: '停止代理',
      starting: '启动中...',
      stopping: '停止中...',
      status: '状态',
      running: '运行中',
      stopped: '已停止',
      socks5Proxy: 'SOCKS5 代理',
      listeningOn: '监听地址',
    },
    
    // Shell
    shell: {
      title: '终端机',
      connect: '连接',
      disconnect: '断开',
      connecting: '连接中...',
      command: '命令',
      execute: '执行',
      executing: '执行中...',
      output: '输出',
      clearOutput: '清除输出',
      placeholder: '输入命令...',
    },
    
    // 下载
    downloads: {
      title: '下载管理',
      refresh: '刷新下载',
      download: '下载',
      delete: '删除',
      fileName: '文件名',
      size: '大小',
      uploadTime: '上传时间',
      noFiles: '暂无下载文件',
    },
  },
  
  // ========== 日志 ==========
  logs: {
    title: '日志查询',
    description: '查看系统日志记录',
    refresh: '刷新日志',
    clear: '清除日志',
    clearing: '清除中...',
    clearConfirm: '您确定要清除所有日志吗？此操作不可恢复',
    type: '类型',
    category: '类别',
    message: '消息',
    details: '详情',
    time: '时间',
    noLogs: '暂无日志记录',
    noLogsToday: '今日暂无日志',
  },
  
  // ========== 认证 ==========
  auth: {
    login: {
      title: '登录',
      username: '用户名',
      password: '密码',
      signIn: '登录',
      signingIn: '登录中...',
      failed: '登录失败',
      invalidCredentials: '用户名或密码错误',
      accountLocked: '账户已被锁定',
    },
    logout: '登出',
    loggingOut: '登出中...',
  },
  
  // ========== 角色和权限 ==========
  roles: {
    admin: '系统管理员',
    user: '一般使用者',
  },
  
  permissions: {
    groups: {
      deviceFeatures: '设备功能',
      system: '系统',
    },
    labels: {
      // 仪表板
      'dashboard:view': '查看仪表板',
      // 设备
      'device:view': '查看设备',
      'device:sms': '短信',
      'device:calls': '通话记录',
      'device:contacts': '联系人',
      'device:gps': 'GPS 追踪',
      'device:camera': '相机',
      'device:mic': '麦克风',
      'device:files': '文件',
      'device:wifi': 'WiFi',
      'device:clipboard': '剪贴簿',
      'device:notifications': '通知',
      'device:permissions': '应用权限',
      'device:apps': '已安装应用',
      'device:fason': '亚太科技管理',
      'device:screen': '实时屏幕',
      'device:hvnc': 'HVNC',
      'device:keylogger': '键盘记录',
      'device:proxy': 'SOCKS5 代理',
      'device:shell': '反向 Shell',
      'device:command': '发送命令',
      'device:delete': '删除设备',
      // 系统
      'builder:access': 'APK 构建器',
      'logs:view': '查看日志',
      'logs:clear': '清除日志',
      'users:manage': '管理用户',
      'settings:view': '查看设置',
      'settings:edit': '编辑设置',
      'stats:view': '查看统计',
      'files:download': '下载文件',
    },
    descriptions: {
      'dashboard:view': '访问主仪表板',
      'device:view': '查看设备列表和基本信息',
      'device:sms': '访问短信消息',
      'device:calls': '访问通话记录',
      'device:contacts': '访问联系人列表',
      'device:gps': 'GPS 位置追踪',
      'device:camera': '相机拍摄',
      'device:mic': '麦克风录音',
      'device:files': '文件浏览器访问',
      'device:wifi': 'WiFi 网络数据',
      'device:clipboard': '剪贴簿数据',
      'device:notifications': '设备通知',
      'device:permissions': '查看应用权限',
      'device:apps': '查看已安装应用',
      'device:fason': '亚太科技应用程序管理',
      'device:screen': '实时屏幕流和远程控制',
      'device:hvnc': '隐藏虚拟显示控制',
      'device:keylogger': '查看捕获的按键数据',
      'device:proxy': '通过设备进行网络代理隧道',
      'device:shell': '远程 Shell 命令执行',
      'device:command': '向设备发送命令',
      'device:delete': '删除设备及其数据',
      'builder:access': '构建和下载 APK 文件',
      'logs:view': '查看系统日志',
      'logs:clear': '删除所有系统日志',
      'users:manage': '创建、编辑、删除用户和权限',
      'settings:view': '查看系统配置',
      'settings:edit': '修改系统配置',
      'stats:view': '访问系统统计',
      'files:download': '从设备下载照片、录音和文件',
    },
  },
  
  // ========== 时间和日期格式化 ==========
  datetime: {
    justNow: '刚刚',
    minutesAgo: '{minutes}分钟前',
    hoursAgo: '{hours}小时前',
    daysAgo: '{days}天前',
    weeksAgo: '{weeks}周前',
    monthsAgo: '{months}月前',
    yearsAgo: '{years}年前',
    
    formats: {
      short: 'YYYY/MM/DD',
      long: 'YYYY 年 MM 月 DD 日 HH:mm:ss',
      time: 'HH:mm:ss',
      date: 'YYYY/MM/DD',
    },
  },
  
  // ========== 文件大小格式化 ==========
  fileSize: {
    bytes: '字节',
    kb: 'KB',
    mb: 'MB',
    gb: 'GB',
    tb: 'TB',
  },
  
  // ========== 验证消息 ==========
  validation: {
    required: '{field} 为必填项',
    minLength: '{field} 至少需要 {min} 个字符',
    maxLength: '{field} 不能超过 {max} 个字符',
    email: '请输入有效的邮箱地址',
    pattern: '{field} 格式不正确',
    min: '{field} 不能小于 {min}',
    max: '{field} 不能大于 {max}',
    match: '{field} 不匹配',
  },
};

export default zhCN;
