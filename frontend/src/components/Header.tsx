import { useState } from 'react';

interface HeaderProps {
  onNavigate?: (section: string) => void;
  onShowAdmin?: () => void;
}

export function Header({ onNavigate, onShowAdmin }: HeaderProps) {
  const [isMobileMenuOpen, setIsMobileMenuOpen] = useState(false);

  const navItems = [
    { label: 'Home', href: '#home' },
    { label: 'About UBCA', href: '#about' },
    { label: 'Our Churches', href: '#churches' },
    { label: 'Ministries', href: '#ministries' },
    { label: 'Mission & Outreach', href: '#mission' },
    { label: 'Projects', href: '#projects' },
    { label: 'Events', href: '#events' },
    { label: 'Resources', href: '#resources' },
    { label: 'Gallery', href: '#gallery' },
    { label: 'Contact Us', href: '#contact' },
  ];

  return (
    <>
      {/* Top Info Bar */}
      <div className="top-bar">
        <div className="top-bar-content">
          <span>Together in Christ... For His Glory...</span>
          <div className="top-bar-contact">
            <a href="mailto:ubcodisha@gmail.com">📧 ubcodisha@gmail.com</a>
            <span>📞 +91-9437 123456</span>
            <div className="social-icons">
              <a href="#" title="Facebook">f</a>
              <a href="#" title="YouTube">▶</a>
              <a href="#" title="WhatsApp">W</a>
            </div>
          </div>
        </div>
      </div>

      {/* Main Header */}
      <header className="main-header">
        <div className="header-top">
          {/* Logo Section */}
          <div className="logo-section">
            <img src="/ubca-logo.jpeg" alt="Utkal Baptist Churches Association Logo" className="logo-image"/>
          </div>
          
          {/* Center Brand */}
          <div className="brand-center">
            <h1>Utkal Baptist Churches Association</h1>
            <h2>(UBCA)</h2>
            <p className="tagline">Proclaiming Christ • Building Churches • Transforming Lives</p>
          </div>
          
          {/* Bible Verse */}
          <div className="bible-verse">
            <span className="verse-text">Thus far<br/>the LORD<br/>has helped us.</span>
            <span className="verse-ref">1 Samuel 7:12</span>
          </div>
        </div>

        {/* Navigation Menu */}
        <nav className={`main-nav ${isMobileMenuOpen ? 'mobile-open' : ''}`}>
          <a href="#home" className="nav-item" onClick={() => onNavigate?.('home')}>
            🏠 Home
          </a>
          {navItems.slice(1).map((item) => (
            <a 
              key={item.label}
              href={item.href} 
              className="nav-item"
              onClick={() => {
                onNavigate?.(item.label.toLowerCase().replace(/\s+/g, '-'));
                setIsMobileMenuOpen(false);
              }}
            >
              {item.label}
            </a>
          ))}
          {/* <button 
            className="nav-item admin-btn"
            onClick={onShowAdmin}
            title="Admin access"
          >
            ⚙️
          </button> */}
        </nav>
      </header>
    </>
  );
}
