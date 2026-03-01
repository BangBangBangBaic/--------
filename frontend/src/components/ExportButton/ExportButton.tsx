import { useState } from 'react'
import { motion, AnimatePresence } from 'framer-motion'
import { exportApi } from '@/services/api'
import styles from './ExportButton.module.css'

interface ExportButtonProps {
  resourceIds: number[]
  learningPathId?: number
}

export default function ExportButton({ resourceIds, learningPathId }: ExportButtonProps) {
  const [open, setOpen] = useState(false)
  const [exporting, setExporting] = useState(false)

  const handleExport = async (type: 'pdf' | 'word') => {
    setExporting(true)
    try {
      const data = { resourceIds, learningPathId }
      const res = type === 'pdf'
        ? await exportApi.exportPdf(data)
        : await exportApi.exportWord(data)

      // 创建下载链接
      const blob = new Blob([res.data], {
        type: type === 'pdf'
          ? 'application/pdf'
          : 'application/vnd.openxmlformats-officedocument.wordprocessingml.document',
      })
      const url = URL.createObjectURL(blob)
      const a = document.createElement('a')
      a.href = url
      a.download = `学习推荐.${type === 'pdf' ? 'pdf' : 'docx'}`
      a.click()
      URL.revokeObjectURL(url)
    } catch (e) {
      console.error('导出失败', e)
    } finally {
      setExporting(false)
      setOpen(false)
    }
  }

  return (
    <div className={styles.wrapper}>
      <button
        className={styles.trigger}
        onClick={() => setOpen(!open)}
        disabled={exporting}
      >
        {exporting ? (
          <span className={styles.spinner} />
        ) : (
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
            <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4" />
            <polyline points="7 10 12 15 17 10" />
            <line x1="12" y1="15" x2="12" y2="3" />
          </svg>
        )}
        导出
      </button>

      <AnimatePresence>
        {open && (
          <motion.div
            className={styles.dropdown}
            initial={{ opacity: 0, y: -4, scale: 0.96 }}
            animate={{ opacity: 1, y: 0, scale: 1 }}
            exit={{ opacity: 0, y: -4, scale: 0.96 }}
            transition={{ duration: 0.15 }}
          >
            <button
              className={styles.option}
              onClick={() => handleExport('pdf')}
            >
              <span className={styles.optionIcon}>📄</span>
              <div>
                <div className={styles.optionLabel}>导出 PDF</div>
                <div className={styles.optionDesc}>适合打印和分享</div>
              </div>
            </button>
            <button
              className={styles.option}
              onClick={() => handleExport('word')}
            >
              <span className={styles.optionIcon}>📝</span>
              <div>
                <div className={styles.optionLabel}>导出 Word</div>
                <div className={styles.optionDesc}>可编辑的文档格式</div>
              </div>
            </button>
          </motion.div>
        )}
      </AnimatePresence>
    </div>
  )
}
