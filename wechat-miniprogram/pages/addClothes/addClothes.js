// pages/addClothes/addClothes.js
const app = getApp()
const request = require('../../utils/request')

Page({
  data: {
    category: 'TOP',
    subCategory: '',
    color: '',
    brand: '',
    season: 'ALL',
    note: '',
    selectedScenes: [],
    loading: false,

    // 选项
    colorOptions: ['#FFFFFF', '#000000', '#808080', '#FF0000', '#0000FF', '#008000', '#FFFF00', '#FFA500'],
    seasonOptions: [
      { label: '四季', value: 'ALL' },
      { label: '春季', value: 'SPRING' },
      { label: '夏季', value: 'SUMMER' },
      { label: '秋季', value: 'AUTUMN' },
      { label: '冬季', value: 'WINTER' }
    ],
    sceneOptions: [
      { label: '通勤', value: 'COMMUTE' },
      { label: '休闲', value: 'CASUAL' },
      { label: '运动', value: 'SPORTS' },
      { label: '约会', value: 'DATE' },
      { label: '商务', value: 'BUSINESS' }
    ]
  },

  onCategorySelect(e) {
    this.setData({ category: e.currentTarget.dataset.category })
  },

  onSubCategoryInput(e) {
    this.setData({ subCategory: e.detail.value })
  },

  onColorSelect(e) {
    this.setData({ color: e.currentTarget.dataset.color })
  },

  onColorInput(e) {
    this.setData({ color: e.detail.value })
  },

  onBrandInput(e) {
    this.setData({ brand: e.detail.value })
  },

  onSeasonSelect(e) {
    this.setData({ season: e.currentTarget.dataset.season })
  },

  onSceneToggle(e) {
    const scene = e.currentTarget.dataset.scene
    const { selectedScenes } = this.data
    
    if (selectedScenes.includes(scene)) {
      this.setData({
        selectedScenes: selectedScenes.filter(s => s !== scene)
      })
    } else {
      this.setData({
        selectedScenes: [...selectedScenes, scene]
      })
    }
  },

  onNoteInput(e) {
    this.setData({ note: e.detail.value })
  },

  async onSubmit() {
    const { category, color, subCategory, brand, season, note, selectedScenes } = this.data
    const userId = app.getUserId()

    if (!category) {
      wx.showToast({ title: '请选择品类', icon: 'none' })
      return
    }
    if (!color) {
      wx.showToast({ title: '请输入颜色', icon: 'none' })
      return
    }

    this.setData({ loading: true })

    try {
      await request.post('/wardrobe/items', {
        userId,
        category,
        subCategory,
        color,
        brand,
        season,
        styleTags: JSON.stringify(selectedScenes),
        note
      })

      wx.showToast({
        title: '添加成功',
        icon: 'success'
      })

      setTimeout(() => {
        wx.navigateBack()
      }, 1000)

    } catch (err) {
      console.error('添加失败:', err)
      wx.showToast({
        title: '添加失败',
        icon: 'none'
      })
    } finally {
      this.setData({ loading: false })
    }
  }
})
