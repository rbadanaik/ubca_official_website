interface NewsItem {
  id: string;
  title: string;
  titleOdia?: string;
  content: string;
  date: string;
  category?: string;
  link?: string;
}

interface NewsProps {
  items: NewsItem[];
  title?: string;
}

export function NewsSection({ items, title = 'Latest News' }: NewsProps) {
  return (
    <section className="news-section">
      <div className="news-container">
        <h2 className="news-title">{title}</h2>
        <div className="news-grid">
          {items.map((item) => (
            <article key={item.id} className="news-card">
              <div className="news-header">
                <span className="news-category">{item.category || 'News'}</span>
              </div>
              <h3 className="news-heading">{item.title}</h3>
              {item.titleOdia && (
                <p className="news-heading-odia">{item.titleOdia}</p>
              )}
              <p className="news-excerpt">{item.content}</p>
              {item.link && (
                <a href={item.link} className="news-link">
                  View All News →
                </a>
              )}
            </article>
          ))}
        </div>
      </div>
    </section>
  );
}
