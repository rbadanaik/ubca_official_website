import { ubcaContent } from '../data/ubcaContent';
import { Footer } from './Footer';
import { Header } from './Header';

export function MinistriesPage({ onShowAdmin, onNavigate }: { onShowAdmin?: () => void; onNavigate?: (page: string) => void }) {
  const ministries = [
    ubcaContent.ministries.youthMinistry,
    ubcaContent.ministries.sundaySchoolMinistry,
    ubcaContent.ministries.womenMinistry,
    ubcaContent.ministries.prayerCommittee,
  ];

  return (
    <div className="website-container">
      <Header onShowAdmin={onShowAdmin} onNavigate={onNavigate} />
      
      {/* Page Banner */}
      <div style={{
        background: 'linear-gradient(135deg, #003d82 0%, #0052b3 100%)',
        color: 'white',
        padding: '60px 20px',
        textAlign: 'center'
      }}>
        <h1 style={{ fontSize: '48px', marginBottom: '10px', fontWeight: 'bold' }}>Ministries & Committees</h1>
        <p style={{ fontSize: '18px', opacity: 0.9 }}>Serving the Church and Community</p>
      </div>

      {/* Main Content */}
      <div style={{ maxWidth: '1900px', margin: '0 auto', padding: '60px 20px' }}>
        
        {ministries.map((ministry, index) => (
          <section key={index} style={{ marginBottom: '60px' }}>
            <div style={{
              backgroundColor: index % 2 === 0 ? '#f0f8ff' : '#fff9f0',
              padding: '40px',
              borderRadius: '8px',
              borderLeft: '5px solid #ffd700'
            }}>
              <h2 style={{ color: '#003d82', fontSize: '28px', marginBottom: '10px' }}>
                {ministry.name}
              </h2>
              <p style={{ color: '#666', fontSize: '14px', fontStyle: 'italic', marginBottom: '20px' }}>
                {ministry.nameOdia}
              </p>
              <div style={{
                lineHeight: '1.8',
                color: '#333',
                fontSize: '15px',
                whiteSpace: 'pre-wrap'
              }}>
                {ministry.content}
              </div>
            </div>
          </section>
        ))}
      </div>

      <Footer />
    </div>
  );
}
