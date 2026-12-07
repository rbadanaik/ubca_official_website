interface EventItem {
  id: string;
  title: string;
  titleOdia?: string;
  date: string;
  venue: string;
  description?: string;
  link?: string;
}

interface EventsProps {
  items: EventItem[];
  title?: string;
}

export function EventsSection({ items, title = 'Upcoming Events' }: EventsProps) {
  return (
    <section className="events-section">
      <div className="events-container">
        <h2 className="events-title">{title}</h2>
        <div className="events-list">
          {items.map((item) => (
            <article key={item.id} className="event-item">
              <div className="event-date-box">
                <div className="event-month">
                  {new Date(item.date).toLocaleDateString('en-US', { month: 'short' })}
                </div>
                <div className="event-day">
                  {new Date(item.date).toLocaleDateString('en-US', { day: 'numeric' })}
                </div>
                <div className="event-year">
                  {new Date(item.date).toLocaleDateString('en-US', { year: 'numeric' })}
                </div>
              </div>
              <div className="event-details">
                <h3 className="event-title">{item.title}</h3>
                {item.titleOdia && (
                  <p className="event-title-odia">{item.titleOdia}</p>
                )}
                <p className="event-venue">
                  <strong>{item.venue}</strong>
                </p>
                {item.description && (
                  <p className="event-description">{item.description}</p>
                )}
              </div>
            </article>
          ))}
        </div>
        <a href="#events" className="view-all-events">
          View All Events →
        </a>
      </div>
    </section>
  );
}
