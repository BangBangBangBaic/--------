import styles from './Footer.module.css'

export default function Footer() {
  return (
    <footer className={styles.footer}>
      <div className={styles.inner}>
        <div className={styles.left}>
          <span className={styles.brand}>📚 学习推荐</span>
          <span className={styles.desc}>发现最适合你的学习路线</span>
        </div>
        <div className={styles.right}>
          <span className={styles.copy}>
            © {new Date().getFullYear()} LearnPath. All Rights Reserved.
          </span>
        </div>
      </div>
    </footer>
  )
}
