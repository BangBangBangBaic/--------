import { create } from 'zustand'

export type ThemeMode = 'light' | 'dark'

interface ThemeState {
  mode: ThemeMode
  hue: number // 主题色相 0-360
  toggleMode: () => void
  setHue: (hue: number) => void
}

export const useThemeStore = create<ThemeState>((set) => ({
  mode: (localStorage.getItem('themeMode') as ThemeMode) || 'light',
  hue: Number(localStorage.getItem('themeHue') || '250'),

  toggleMode: () =>
    set((state) => {
      const newMode = state.mode === 'light' ? 'dark' : 'light'
      localStorage.setItem('themeMode', newMode)
      document.documentElement.setAttribute('data-theme', newMode)
      return { mode: newMode }
    }),

  setHue: (hue: number) => {
    localStorage.setItem('themeHue', String(hue))
    document.documentElement.style.setProperty('--primary-hue', String(hue))
    set({ hue })
  },
}))
