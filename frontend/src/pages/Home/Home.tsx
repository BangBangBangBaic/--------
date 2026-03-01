import { useNavigate } from 'react-router-dom'
import { motion } from 'framer-motion'
import { SearchBar } from '@/components/SearchBar'
import { useRecommendStore } from '@/stores'
import styles from './Home.module.css'

const categories = [
  { icon: '💻', label: '前端开发', query: '前端开发' },
  { icon: '☕', label: 'Java 后端', query: 'Java 后端' },
  { icon: '🐍', label: 'Python', query: 'Python' },
  { icon: '🤖', label: '人工智能', query: '人工智能' },
  { icon: '📊', label: '数据结构', query: '数据结构与算法' },
  { icon: '☁️', label: '云原生', query: '云原生 Kubernetes' },
  { icon: '📱', label: '移动开发', query: '移动端开发' },
  { icon: '🛡️', label: '网络安全', query: '网络安全' },
]

export default function Home() {
  const navigate = useNavigate()
  const { setSearchKeyword } = useRecommendStore()

  const handleSearch = (keyword: string) => {
    setSearchKeyword(keyword)
    navigate(`/result?q=${encodeURIComponent(keyword)}`)
  }

  return (
    <div className={styles.page}>
      {/* Banner 区域 */}
      <section className={styles.banner}>
        <div className={styles.bannerBg} />
        <div className={styles.bannerContent}>
          <motion.div
            initial={{ opacity: 0, y: 30 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.6 }}
            className={styles.heroText}
          >
            <h1 className={styles.heroTitle}>
              发现你的
              <span className={styles.gradient}>学习路线</span>
            </h1>
            <p className={styles.heroDesc}>
              输入你想学习的方向，智能推荐最适合的书籍、网站和技术博客，一键生成学习计划
            </p>
          </motion.div>

          <motion.div
            initial={{ opacity: 0, y: 20 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.6, delay: 0.2 }}
            className={styles.searchWrapper}
          >
            <SearchBar onSearch={handleSearch} size="large" autoFocus />
          </motion.div>

          {/* 热门标签 */}
          <motion.div
            className={styles.hotTags}
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            transition={{ duration: 0.5, delay: 0.4 }}
          >
            <span className={styles.hotLabel}>热门：</span>
            {['React 入门', 'Spring Boot', 'LeetCode 刷题', '系统设计'].map(
              (tag) => (
                <button
                  key={tag}
                  className={styles.hotTag}
                  onClick={() => handleSearch(tag)}
                >
                  {tag}
                </button>
              )
            )}
          </motion.div>
        </div>
      </section>

      {/* 分类区域 */}
      <section className={styles.categories}>
        <div className="container">
          <motion.h2
            className={styles.sectionTitle}
            initial={{ opacity: 0, y: 16 }}
            whileInView={{ opacity: 1, y: 0 }}
            viewport={{ once: true }}
            transition={{ duration: 0.5 }}
          >
            探索学习方向
          </motion.h2>
          <div className={styles.categoryGrid}>
            {categories.map((cat, index) => (
              <motion.button
                key={cat.label}
                className={styles.categoryCard}
                onClick={() => handleSearch(cat.query)}
                initial={{ opacity: 0, y: 16 }}
                whileInView={{ opacity: 1, y: 0 }}
                viewport={{ once: true }}
                transition={{ duration: 0.4, delay: index * 0.06 }}
                whileHover={{ y: -4, scale: 1.02 }}
                whileTap={{ scale: 0.98 }}
              >
                <span className={styles.categoryIcon}>{cat.icon}</span>
                <span className={styles.categoryLabel}>{cat.label}</span>
              </motion.button>
            ))}
          </div>
        </div>
      </section>

      {/* 特性展示 */}
      <section className={styles.features}>
        <div className="container">
          <motion.h2
            className={styles.sectionTitle}
            initial={{ opacity: 0, y: 16 }}
            whileInView={{ opacity: 1, y: 0 }}
            viewport={{ once: true }}
            transition={{ duration: 0.5 }}
          >
            为你而设计
          </motion.h2>
          <div className={styles.featureGrid}>
            {[
              {
                icon: '🎯',
                title: '精准推荐',
                desc: '根据你的学习目标，智能匹配最合适的学习资源，从入门到精通',
              },
              {
                icon: '🗺️',
                title: '路线规划',
                desc: '自动生成循序渐进的学习路线，让你不再迷茫，有条不紊地学习',
              },
              {
                icon: '📥',
                title: '一键导出',
                desc: '将推荐结果和学习计划导出为 PDF 或 Word 文档，随时查阅',
              },
              {
                icon: '❤️',
                title: '收藏管理',
                desc: '收藏感兴趣的资源，构建你的个人学习资料库',
              },
            ].map((feature, index) => (
              <motion.div
                key={feature.title}
                className={styles.featureCard}
                initial={{ opacity: 0, y: 20 }}
                whileInView={{ opacity: 1, y: 0 }}
                viewport={{ once: true }}
                transition={{ duration: 0.4, delay: index * 0.1 }}
              >
                <span className={styles.featureIcon}>{feature.icon}</span>
                <h3 className={styles.featureTitle}>{feature.title}</h3>
                <p className={styles.featureDesc}>{feature.desc}</p>
              </motion.div>
            ))}
          </div>
        </div>
      </section>
    </div>
  )
}
