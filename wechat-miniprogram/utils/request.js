/** utils/request.js **/
const app = getApp()

const BASE_URL = 'http://localhost:8080/api/v1'

/**
 * 封装 wx.request
 * @param {Object} options
 */
function request(options) {
  return new Promise((resolve, reject) => {
    wx.request({
      url: BASE_URL + options.url,
      method: options.method || 'GET',
      data: options.data || {},
      header: {
        'Content-Type': 'application/json',
        ...options.header
      },
      success: (res) => {
        if (res.statusCode >= 200 && res.statusCode < 300) {
          resolve(res.data)
        } else {
          console.error('请求失败:', res)
          wx.showToast({
            title: res.data?.message || '请求失败',
            icon: 'none'
          })
          reject(res)
        }
      },
      fail: (err) => {
        console.error('网络错误:', err)
        wx.showToast({
          title: '网络错误，请检查连接',
          icon: 'none'
        })
        reject(err)
      }
    })
  })
}

module.exports = {
  /**
   * GET 请求
   */
  get(url, data = {}) {
    return request({ url, method: 'GET', data })
  },

  /**
   * POST 请求
   */
  post(url, data = {}) {
    return request({ url, method: 'POST', data })
  },

  /**
   * PUT 请求
   */
  put(url, data = {}) {
    return request({ url, method: 'PUT', data })
  },

  /**
   * DELETE 请求
   */
  delete(url, data = {}) {
    return request({ url, method: 'DELETE', data })
  },

  // 用户相关接口
  user: {
    // 创建/更新用户画像
    createProfile(data) {
      return this.post('/user/profile', data)
    },
    // 查询用户画像
    getProfile(userId) {
      return this.get(`/user/profile/${userId}`)
    }
  },

  // 衣柜相关接口
  wardrobe: {
    // 查询衣柜列表
    getItems(userId) {
      return this.get(`/wardrobe/items/${userId}`)
    },
    // 添加单品
    addItem(data) {
      return this.post('/wardrobe/items', data)
    }
  },

  // 穿搭推荐接口
  outfit: {
    // 今日穿搭推荐
    getToday(userId) {
      return this.get(`/outfit/today/${userId}`)
    },
    // 创建穿搭请求
    createRequest(data) {
      return this.post('/outfit/request', data)
    },
    // 提交反馈
    submitFeedback(data) {
      return this.post('/outfit/feedback', data)
    }
  }
}
