// app.js
App({
  globalData: {
    userInfo: null,
    userId: null,
    baseUrl: 'http://localhost:8080/api/v1'
  },

  onLaunch() {
    // 检查登录状态
    const userId = wx.getStorageSync('userId')
    if (userId) {
      this.globalData.userId = userId
    }
  },

  setUserId(userId) {
    this.globalData.userId = userId
    wx.setStorageSync('userId', userId)
  },

  getUserId() {
    return this.globalData.userId
  }
})
