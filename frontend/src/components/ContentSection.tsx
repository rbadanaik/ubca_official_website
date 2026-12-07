interface ContentSectionProps {
  title: string;
  content: string;
  image?: string;
  link?: string;
  layout?: 'left' | 'right';
}

export function ContentSection({ 
  title, 
  content, 
  image, 
  link,
  layout = 'left' 
}: ContentSectionProps) {
  return (
    <section className="content-section">
      <div className={`section-container ${layout}`}>
        {image && (
          <div className="section-image">
            <img src={image} alt={title} />
          </div>
        )}
        <div className="section-content">
          <h2 className="section-title">{title}</h2>
          <div className="section-body">
            {content}
          </div>
          {link && (
            <a href={link} className="read-more-btn">
              Read More →
            </a>
          )}
        </div>
      </div>
    </section>
  );
}
