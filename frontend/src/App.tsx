import { useEffect, useState } from 'react';
import { AboutPage } from './components/AboutPage';
import { ChurchesPage } from './components/ChurchesPage';
import { ContactPage } from './components/ContactPage';
import { EventsPage } from './components/EventsPage';
import { GalleryPage } from './components/GalleryPage';
import { Home } from './components/Home';
import { MinistriesPage } from './components/MinistriesPage';
import { MissionPage } from './components/MissionPage';
import { ProjectsPage } from './components/ProjectsPage';
import { ResourcesPage } from './components/ResourcesPage';

type Metric = { label: string; value: number; tone: string }
type Church = { nameEnglish: string; nameOdia: string; status: string; subBranches: number; pastors: number }
type Committee = { type: string; instances: number; members: number; openPositions: number }
type Appointment = { name: string; role: string; church: string; status: string }
type Announcement = { title: string; titleOdia: string; audience: string; published: string; status: string }
type Event = { title: string; titleOdia: string; date: string; venue: string; status: string }
type Dashboard = {
  association: { nameEnglish: string; nameOdia: string; location: string }
  metrics: Metric[]
  churches: Church[]
  committees: Committee[]
  appointments: Appointment[]
  announcements: Announcement[]
  events: Event[]
}

type PageType = 'home' | 'about' | 'churches' | 'ministries' | 'projects' | 'mission' | 'events' | 'resources' | 'gallery' | 'contact'

export default function App() {
  const [dashboard, setDashboard] = useState<Dashboard | null>(null)
  const [error, setError] = useState('')
  const [language, setLanguage] = useState<'en' | 'or'>('en')
  const [showHome, setShowHome] = useState(true)
  const [currentPage, setCurrentPage] = useState<PageType>('home')

  useEffect(() => {
    fetch('/api/v1/demo/dashboard')
      .then(async (response) => {
        if (!response.ok) throw new Error(`Backend returned ${response.status}`)
        return response.json() as Promise<Dashboard>
      })
      .then(setDashboard)
      .catch((cause: Error) => setError(cause.message))
  }, [])

  if (error) return <main className="loading"><strong>Unable to load sample data</strong><span>{error}</span></main>
  if (!dashboard) return <main className="loading"><strong>Loading UBCA sample data…</strong></main>

  // Show public website or admin dashboard
  if (showHome) {
    // Handler for page navigation
    const handleNavigate = (page: string) => {
      const pageMap: { [key: string]: PageType } = {
        'home': 'home',
        'about-ubca': 'about',
        'about': 'about',
        'our-churches': 'churches',
        'churches': 'churches',
        'ministries': 'ministries',
        'mission-&-outreach': 'mission',
        'mission-outreach': 'mission',
        'mission': 'mission',
        'projects': 'projects',
        'events': 'events',
        'resources': 'resources',
        'gallery': 'gallery',
        'contact-us': 'contact',
        'contact': 'contact',
      };
      const targetPage = pageMap[page.toLowerCase()] || 'home';
      setCurrentPage(targetPage);
      window.scrollTo(0, 0);
    };

    // Render the appropriate page based on currentPage
    const renderPage = () => {
      const pageProps = {
        onShowAdmin: () => setShowHome(false),
        onNavigate: handleNavigate,
      };

      switch (currentPage) {
        case 'home':
          return <Home {...pageProps} />;
        case 'about':
          return <AboutPage {...pageProps} />;
        case 'churches':
          return <ChurchesPage {...pageProps} />;
        case 'ministries':
          return <MinistriesPage {...pageProps} />;
        case 'projects':
          return <ProjectsPage {...pageProps} />;
        case 'mission':
          return <MissionPage {...pageProps} />;
        case 'events':
          return <EventsPage {...pageProps} />;
        case 'resources':
          return <ResourcesPage {...pageProps} />;
        case 'gallery':
          return <GalleryPage {...pageProps} />;
        case 'contact':
          return <ContactPage {...pageProps} />;
        default:
          return <Home {...pageProps} />;
      }
    };

    return renderPage();
  }

  return (
    <main className="app-shell">
      <header className="topbar">
        <div className="brand">
          <div className="brand-mark">UB</div>
          <div>
            <strong>UBCA</strong>
            <span>Management POC</span>
          </div>
        </div>
        <nav aria-label="Primary navigation">
          <a className="active" href="#overview">Overview</a>
          <a href="#churches">Churches</a>
          <a href="#committees">Samilani</a>
          <a href="#events">Events</a>
          <button onClick={() => setShowHome(true)} style={{ background: 'none', border: 'none', cursor: 'pointer', color: 'inherit' }}>
            ← Public Website
          </button>
        </nav>
        <div className="language-toggle" aria-label="Language">
          <button className={language === 'en' ? 'active' : ''} onClick={() => setLanguage('en')}>EN</button>
          <button className={language === 'or' ? 'active' : ''} onClick={() => setLanguage('or')}>ଓଡ଼ିଆ</button>
        </div>
      </header>

      <div className="layout">
        <aside className="sidebar">
          <p className="sidebar-label">Administration</p>
          <a className="side-link active" href="#overview"><span>▦</span> Dashboard</a>
          <a className="side-link" href="#churches"><span>⌂</span> Churches</a>
          <a className="side-link" href="#committees"><span>◉</span> Samilani</a>
          <a className="side-link" href="#appointments"><span>♙</span> Leadership</a>
          <a className="side-link" href="#announcements"><span>◫</span> Announcements</a>
          <a className="side-link" href="#events"><span>▣</span> Events</a>
          <div className="demo-note"><strong>Fictional demo data</strong><span>Safe for local POC review</span></div>
        </aside>

        <section className="content">
          <section id="overview" className="welcome">
            <div>
              <p className="eyebrow">Association overview</p>
              <h1>{language === 'en' ? dashboard.association.nameEnglish : dashboard.association.nameOdia}</h1>
              <p>{dashboard.association.location} · Sample administrator view</p>
            </div>
            <button className="primary-button">+ Add church</button>
          </section>

          <section className="metrics" aria-label="Association metrics">
            {dashboard.metrics.map((metric) => (
              <article className={`metric ${metric.tone}`} key={metric.label}><span>{metric.label}</span><strong>{metric.value}</strong><small>Across the POC</small></article>
            ))}
          </section>

          <section id="churches" className="panel">
            <div className="panel-heading"><div><p className="eyebrow">Organization</p><h2>Church directory</h2></div><button className="text-button">View all →</button></div>
            <div className="table-wrap"><table><thead><tr><th>Church</th><th>Status</th><th>Sub-branches</th><th>Pastors</th></tr></thead><tbody>
              {dashboard.churches.map((church) => <tr key={church.nameEnglish}><td><strong>{language === 'en' ? church.nameEnglish : church.nameOdia}</strong><small>{language === 'en' ? church.nameOdia : church.nameEnglish}</small></td><td><span className="badge">{church.status}</span></td><td>{church.subBranches}</td><td>{church.pastors}</td></tr>)}
            </tbody></table></div>
          </section>

          <div className="two-column">
            <section id="committees" className="panel">
              <div className="panel-heading"><div><p className="eyebrow">Association committees</p><h2>Samilani overview</h2></div></div>
              <div className="committee-list">
                {dashboard.committees.map((committee) => <article key={committee.type}><div><strong>{committee.type}</strong><span>{committee.instances} instances</span></div><div className="committee-stats"><span><b>{committee.members}</b> members</span><span><b>{committee.openPositions}</b> open</span></div></article>)}
              </div>
            </section>

            <section id="appointments" className="panel">
              <div className="panel-heading"><div><p className="eyebrow">Recent records</p><h2>Leadership appointments</h2></div></div>
              <div className="appointment-list">
                {dashboard.appointments.map((appointment) => <article key={appointment.name}><div className="avatar">{appointment.name.split(' ').map((part) => part[0]).join('')}</div><div><strong>{appointment.name}</strong><span>{appointment.role}</span><small>{appointment.church}</small></div><span className="badge">{appointment.status}</span></article>)}
              </div>
            </section>
          </div>

          <div className="two-column">
            <section id="announcements" className="panel">
              <div className="panel-heading"><div><p className="eyebrow">Communication</p><h2>Announcements</h2></div><button className="text-button">Publish</button></div>
              <div className="feed-list">
                {dashboard.announcements.map((item) => <article key={item.title}><div className="feed-icon">◫</div><div><strong>{language === 'en' ? item.title : item.titleOdia}</strong><span>{item.audience} · {item.published}</span></div><span className="badge">{item.status}</span></article>)}
              </div>
            </section>

            <section id="events" className="panel">
              <div className="panel-heading"><div><p className="eyebrow">Calendar</p><h2>Upcoming events</h2></div><button className="text-button">View calendar</button></div>
              <div className="event-list">
                {dashboard.events.map((item) => <article key={item.title}><time><strong>{item.date.slice(8)}</strong><span>{new Date(`${item.date}T00:00:00`).toLocaleString(language === 'en' ? 'en-IN' : 'or-IN', { month: 'short' })}</span></time><div><strong>{language === 'en' ? item.title : item.titleOdia}</strong><span>{item.venue}</span></div><span className={`badge ${item.status === 'Draft' ? 'draft' : ''}`}>{item.status}</span></article>)}
              </div>
            </section>
          </div>
        </section>
      </div>
    </main>
  )
}
