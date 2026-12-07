import { useEffect, useState } from 'react';
import { apiClient, LeadershipMessage, Ministry, Project, WebsiteSettings } from '../api/client';
import { ubcaContent } from '../data/ubcaContent';
import { Footer } from './Footer';
import { Header } from './Header';
import { HeroSection } from './HeroSection';

export function Home({ onShowAdmin, onNavigate }: { onShowAdmin?: () => void; onNavigate?: (page: string) => void }) {
  const [settings, setSettings] = useState<WebsiteSettings | null>(null);
  const [ministries, setMinistries] = useState<Ministry[]>([]);
  const [projects, setProjects] = useState<Project[]>([]);
  const [messages, setMessages] = useState<LeadershipMessage[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    async function loadHomeData() {
      try {
        setLoading(true);
        const [settingsData, ministriesData, projectsData, messagesData] = await Promise.all([
          apiClient.getSettings(),
          apiClient.getMinistries(),
          apiClient.getProjects(),
          apiClient.getMessages(),
        ]);

        setSettings(settingsData);
        setMinistries(ministriesData);
        setProjects(projectsData);
        setMessages(messagesData);
      } catch (err) {
        setError(err instanceof Error ? err.message : 'Failed to load data');
      } finally {
        setLoading(false);
      }
    }

    loadHomeData();
  }, []);

  if (loading) {
    return (
      <div className="loading-container">
        <div className="loading-spinner"></div>
        <p>Loading UBCA Website...</p>
      </div>
    );
  }

  if (error) {
    return (
      <div className="error-container">
        <h2>Error Loading Website</h2>
        <p>{error}</p>
        <p>Please check that the backend server is running on http://localhost:8080</p>
      </div>
    );
  }

  // Prepare events data
  const upcomingEvents = [
    {
      id: '1',
      title: '52nd UBCA Youth Conference 2027',
      date: '2027-02-19',
      venue: 'New Rekeying Baptist Church, Gajapati',
      description: 'Youth ministry annual conference',
    },
    {
      id: '2',
      title: 'Centenary Celebration (1922-2022)',
      date: '2027-02-19',
      venue: 'Paralakhemundi',
      description: 'Celebrating 100 years of UBCA ministry',
    },
  ];

  // Prepare news items
  const newsItems = [
    {
      id: 'news-1',
      title: 'UBCA conducts Leadership Development Training',
      content: 'UBCA continues to empower church leaders through comprehensive training programs...',
      category: 'Training',
      date: new Date().toISOString(),
    },
    {
      id: 'news-2',
      title: 'CBM Scholarship Support for Needy Students',
      content: 'UBCA scholarship program supports underprivileged students in Baptist schools...',
      category: 'Education',
      date: new Date().toISOString(),
    },
    {
      id: 'news-3',
      title: 'Go or Send Mission Expansion in Unreached Areas',
      content: 'UBCA mission initiative reaches new communities with Gospel message...',
      category: 'Mission',
      date: new Date().toISOString(),
    },
    {
      id: 'news-4',
      title: 'New Administrative Building at Paralakhemundi',
      content: 'UBCA opens new administrative headquarters to serve better...',
      category: 'Development',
      date: new Date().toISOString(),
    },
  ];

  return (
    <div className="website-container">
      <Header onShowAdmin={onShowAdmin} onNavigate={onNavigate} />
      
      {/* Hero Section */}
      <HeroSection onKnowMore={() => {
        const element = document.getElementById('about');
        element?.scrollIntoView({ behavior: 'smooth' });
      }} />

      {/* Main Content Grid - About, Vision, Events, News */}
      <div id="about" className="main-content-grid">
        {/* About UBCA */}
        <div className="content-grid-item">
          <section className="section-box">
            <h2 className="section-box-title">About UBCA</h2>
            <div className="about-content-wrapper">
              <img src="/ubca-office.jpeg" alt="UBCA Office and Members" className="about-image"/>
              <div className="about-text">
                <p className="section-box-subtitle">
                  Utkal Baptist Churches Association (UBCA) is a fellowship of 35 mainline churches and over 100 branch churches.
                </p>
                <p className="section-box-text">
                  Founded in 1922, UBCA serves as the coordinating body for Baptist churches across Odisha, promoting spiritual growth, evangelism, and community service.
                </p>
                <button onClick={() => onNavigate?.('about')} className="read-more-btn" style={{ background: 'none', border: 'none', cursor: 'pointer', color: '#0052b3', textDecoration: 'underline' }}>
                  Read More →
                </button>
              </div>
            </div>
          </section>
        </div>

        {/* Our Vision */}
        <div className="content-grid-item">
          <section className="section-box vision-box">
            <h2 className="section-box-title">Our Vision</h2>
            <p className="vision-text">
              "To see vibrant churches,<br />
              <strong>transformed lives</strong> and<br />
              <strong>a Christ-centered society<br />in Odisha</strong>"
            </p>
          </section>
        </div>

        {/* Upcoming Events */}
        <div className="content-grid-item events-box-container">
          <section className="section-box events-box">
            <h2 className="section-box-title">Upcoming Events</h2>
            <div className="events-compact-list">
              {upcomingEvents.map((event) => (
                <div key={event.id} className="event-compact-item">
                  <div className="event-date-compact">
                    <span className="month">
                      {new Date(event.date).toLocaleDateString('en-US', { month: 'short' }).toUpperCase()}
                    </span>
                    <span className="day">
                      {new Date(event.date).getDate()}
                    </span>
                  </div>
                  <div className="event-info-compact">
                    <h4>{event.title}</h4>
                    <p>{event.venue}</p>
                  </div>
                </div>
              ))}
            </div>
            <a href="#" className="view-all-events">View All Events →</a>
          </section>
        </div>

        {/* Latest News */}
        <div className="content-grid-item news-box-container">
          <section className="section-box news-box">
            <h2 className="section-box-title">Latest News</h2>
            <ul className="news-compact-list">
              {newsItems.map((news) => (
                <li key={news.id} className="news-compact-item">
                  <span className="news-bullet">▪</span>
                  <span className="news-text">{news.title}</span>
                </li>
              ))}
            </ul>
            <a href="#" className="view-all-news">View All News →</a>
          </section>
        </div>
      </div>

      {/* Ministries Section - Link to Ministries Page */}
      <section id="ministries" className="full-width-section">
        <div className="section-header">
          <h2>Ministries</h2>
        </div>
        <div className="ministries-grid">
          <div className="ministry-card" onClick={() => onNavigate?.('ministries')} style={{ cursor: 'pointer' }}>
            <h3>Youth Ministry (Khristiya Udjogo Samiti Sammilani)</h3>
            <p className="ministry-odia">ଯୁବ ମନ୍ତ୍ରଣାଳୟ</p>
            <p className="ministry-description">
              Equipping young people for spiritual growth and Christian service
            </p>
          </div>
          <div className="ministry-card" onClick={() => onNavigate?.('ministries')} style={{ cursor: 'pointer' }}>
            <h3>Sunday School Ministry</h3>
            <p className="ministry-odia">ରବିବାର ବିଦ୍ୟାଳୟ</p>
            <p className="ministry-description">
              Nurturing children in biblical knowledge and Christian values
            </p>
          </div>
          <div className="ministry-card" onClick={() => onNavigate?.('ministries')} style={{ cursor: 'pointer' }}>
            <h3>Women Ministry (Mahila Samiti Sammilani)</h3>
            <p className="ministry-odia">ମହିଳା ସମିତି</p>
            <p className="ministry-description">
              Empowering women for spiritual growth and Christian fellowship
            </p>
          </div>
          <div className="ministry-card" onClick={() => onNavigate?.('ministries')} style={{ cursor: 'pointer' }}>
            <h3>Prayer Meeting Committee</h3>
            <p className="ministry-odia">ପ୍ରାର୍ଥନା ସମିତି</p>
            <p className="ministry-description">
              Strengthening spiritual life through prayer and intercession
            </p>
          </div>
        </div>
        <div style={{ textAlign: 'center', marginTop: '20px' }}>
          <button onClick={() => onNavigate?.('ministries')} className="primary-button">
            View All Ministries →
          </button>
        </div>
      </section>

      {/* Projects Section - Link to Projects Page */}
      <section id="projects" className="full-width-section">
        <div className="section-header">
          <h2>Projects</h2>
        </div>
        <div className="projects-grid">
          <div className="project-card" onClick={() => onNavigate?.('projects')} style={{ cursor: 'pointer' }}>
            <h3>Education Support Program</h3>
            <p className="project-odia">ଶିକ୍ଷା ସହାୟତା</p>
            <p className="project-description">
              Class IX-X tuition support for underprivileged students. Supported by CBM India.
            </p>
          </div>
          <div className="project-card" onClick={() => onNavigate?.('projects')} style={{ cursor: 'pointer' }}>
            <h3>Computer Education Centers</h3>
            <p className="project-odia">କମ୍ପ୍ୟୁଟର ଶିକ୍ଷା</p>
            <p className="project-description">
              7 training centers providing PGDCA and professional training. 400+ students trained.
            </p>
          </div>
        </div>
        <div style={{ textAlign: 'center', marginTop: '20px' }}>
          <button onClick={() => onNavigate?.('projects')} className="primary-button">
            View All Projects →
          </button>
        </div>
      </section>

      {/* Leadership Messages */}
      <section className="full-width-section messages-section">
        <div className="section-header">
          <h2>Welcome Messages from Leadership</h2>
        </div>
        <div className="messages-grid">
          {/* President's Message */}
          <div className="message-card">
            <h3>{ubcaContent.home.presidentMessage.name}</h3>
            <p className="designation">{ubcaContent.home.presidentMessage.designation}</p>
            <div className="message-divider"></div>
            <div className="message-text" style={{ whiteSpace: 'pre-wrap', fontSize: '14px', lineHeight: '1.8' }}>
              {ubcaContent.home.presidentMessage.content}
            </div>
            <div className="bible-quote" style={{ marginTop: '20px', fontStyle: 'italic', borderLeft: '4px solid #ffd700', paddingLeft: '15px', color: '#666' }}>
              <p>{ubcaContent.home.presidentMessage.bibleText}</p>
              <p style={{ fontSize: '12px', marginTop: '8px' }}>— {ubcaContent.home.presidentMessage.bibleVerse}</p>
            </div>
            <div className="signature" style={{ marginTop: '20px', whiteSpace: 'pre-wrap', fontSize: '13px', color: '#333' }}>
              {ubcaContent.home.presidentMessage.signature}
            </div>
          </div>

          {/* General Secretary's Message */}
          <div className="message-card">
            <h3>{ubcaContent.home.generalSecretaryMessage.name}</h3>
            <p className="designation">{ubcaContent.home.generalSecretaryMessage.designation}</p>
            <div className="message-divider"></div>
            <div className="message-text" style={{ whiteSpace: 'pre-wrap', fontSize: '14px', lineHeight: '1.8' }}>
              {ubcaContent.home.generalSecretaryMessage.content}
            </div>
            <div className="bible-quote" style={{ marginTop: '20px', fontStyle: 'italic', borderLeft: '4px solid #ffd700', paddingLeft: '15px', color: '#666' }}>
              <p>{ubcaContent.home.generalSecretaryMessage.bibleText}</p>
              <p style={{ fontSize: '12px', marginTop: '8px' }}>— {ubcaContent.home.generalSecretaryMessage.bibleVerse}</p>
            </div>
            <div className="signature" style={{ marginTop: '20px', whiteSpace: 'pre-wrap', fontSize: '13px', color: '#333' }}>
              {ubcaContent.home.generalSecretaryMessage.signature}
            </div>
          </div>
        </div>
      </section>

      {/* Mission Statement Section */}
      <section className="full-width-section mission-statement-section" style={{ backgroundColor: '#f5f5f5' }}>
        <div className="section-header" style={{ maxWidth: '1900px', marginLeft: 'auto', marginRight: 'auto', padding: '50px 20px' }}>
          <h2>Our Mission</h2>
          <p style={{ fontSize: '16px', lineHeight: '1.8', marginTop: '20px', maxWidth: '900px', marginLeft: 'auto', marginRight: 'auto', color: '#333' }}>
            {ubcaContent.home.missionStatement}
          </p>
        </div>
      </section>

      {/* Footer */}
      <Footer 
        phoneNumber={settings?.phoneNumber}
        email={settings?.emailAddress}
      />
    </div>
  );
}
