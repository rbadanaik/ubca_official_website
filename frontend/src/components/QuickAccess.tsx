interface QuickAccessCard {
  icon: string;
  label: string;
  value?: string;
  link: string;
}

interface QuickAccessProps {
  cards?: QuickAccessCard[];
}

export function QuickAccess({ cards }: QuickAccessProps) {
  const defaultCards: QuickAccessCard[] = [
    { icon: '📖', label: 'Our History', link: '#history' },
    { icon: '⛪', label: 'Our Churches\n(35+ Congregations)', link: '#churches' },
    { icon: '👥', label: 'Ministries &\nCommittees', link: '#ministries' },
    { icon: '🤝', label: 'Unions/Fellowships\nGo or Send', link: '#mission' },
    { icon: '📅', label: 'Upcoming Events', link: '#events' },
    { icon: '📰', label: 'Reports &\nPublications', link: '#resources' },
    { icon: '📸', label: 'Photo Gallery', link: '#gallery' },
    { icon: '✉️', label: 'Contact Us', link: '#contact' },
  ];

  const displayCards = cards || defaultCards;

  return (
    <section className="quick-access">
      <div className="quick-access-container">
        {displayCards.map((card, index) => (
          <a key={index} href={card.link} className="quick-access-card">
            <div className="card-icon">{card.icon}</div>
            <div className="card-label">{card.label}</div>
            {card.value && <div className="card-value">{card.value}</div>}
          </a>
        ))}
      </div>
    </section>
  );
}
