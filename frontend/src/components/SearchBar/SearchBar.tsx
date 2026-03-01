import { useState, useRef, useEffect } from 'react'
import { motion, AnimatePresence } from 'framer-motion'
import { useRecommendStore } from '@/stores'
import styles from './SearchBar.module.css'

interface SearchBarProps {
  onSearch: (keyword: string) => void
  size?: 'normal' | 'large'
  placeholder?: string
  autoFocus?: boolean
}

export default function SearchBar({
  onSearch,
  size = 'normal',
  placeholder = '输入你想学习的内容，如「React 入门」「Java 微服务」...',
  autoFocus = false,
}: SearchBarProps) {
  const [value, setValue] = useState('')
  const [focused, setFocused] = useState(false)
  const inputRef = useRef<HTMLInputElement>(null)
  const { searchHistory, clearSearchHistory } = useRecommendStore()

  useEffect(() => {
    if (autoFocus) inputRef.current?.focus()
  }, [autoFocus])

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault()
    if (value.trim()) {
      onSearch(value.trim())
    }
  }

  const handleHistoryClick = (keyword: string) => {
    setValue(keyword)
    onSearch(keyword)
  }

  const showHistory = focused && searchHistory.length > 0 && !value

  return (
    <div className={`${styles.wrapper} ${styles[size]}`}>
      <form className={styles.searchForm} onSubmit={handleSubmit}>
        <div className={`${styles.inputWrapper} ${focused ? styles.focused : ''}`}>
          <svg
            className={styles.searchIcon}
            width="20"
            height="20"
            viewBox="0 0 24 24"
            fill="none"
            stroke="currentColor"
            strokeWidth="2"
            strokeLinecap="round"
            strokeLinejoin="round"
          >
            <circle cx="11" cy="11" r="8" />
            <path d="m21 21-4.35-4.35" />
          </svg>
          <input
            ref={inputRef}
            type="text"
            className={styles.input}
            value={value}
            onChange={(e) => setValue(e.target.value)}
            onFocus={() => setFocused(true)}
            onBlur={() => setTimeout(() => setFocused(false), 200)}
            placeholder={placeholder}
          />
          {value && (
            <button
              type="button"
              className={styles.clearBtn}
              onClick={() => {
                setValue('')
                inputRef.current?.focus()
              }}
            >
              ✕
            </button>
          )}
          <button type="submit" className={styles.submitBtn}>
            搜索
          </button>
        </div>
      </form>

      {/* 搜索历史 */}
      <AnimatePresence>
        {showHistory && (
          <motion.div
            className={styles.historyPanel}
            initial={{ opacity: 0, y: -8 }}
            animate={{ opacity: 1, y: 0 }}
            exit={{ opacity: 0, y: -8 }}
            transition={{ duration: 0.2 }}
          >
            <div className={styles.historyHeader}>
              <span>搜索历史</span>
              <button onClick={clearSearchHistory}>清除</button>
            </div>
            <div className={styles.historyList}>
              {searchHistory.map((item, index) => (
                <button
                  key={index}
                  className={styles.historyItem}
                  onClick={() => handleHistoryClick(item)}
                >
                  <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2">
                    <polyline points="12,8 12,12 14,14" />
                    <circle cx="12" cy="12" r="10" />
                  </svg>
                  {item}
                </button>
              ))}
            </div>
          </motion.div>
        )}
      </AnimatePresence>
    </div>
  )
}
