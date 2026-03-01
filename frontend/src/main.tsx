import React from 'react'
import ReactDOM from 'react-dom/client'
import App from './App'
import './styles/global.css'

// 初始化主题
const savedTheme = localStorage.getItem('themeMode') || 'light'
document.documentElement.setAttribute('data-theme', savedTheme)

const savedHue = localStorage.getItem('themeHue') || '250'
document.documentElement.style.setProperty('--primary-hue', savedHue)

ReactDOM.createRoot(document.getElementById('root')!).render(
  <React.StrictMode>
    <App />
  </React.StrictMode>
)
