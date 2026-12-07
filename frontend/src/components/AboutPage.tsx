import { ubcaContent } from '../data/ubcaContent';
import { Footer } from './Footer';
import { Header } from './Header';

export function AboutPage({ onShowAdmin, onNavigate }: { onShowAdmin?: () => void; onNavigate?: (page: string) => void }) {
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
        <h1 style={{ fontSize: '48px', marginBottom: '10px', fontWeight: 'bold' }}>About UBCA</h1>
        <p style={{ fontSize: '18px', opacity: 0.9 }}>History, Vision, and Mission of Utkal Baptist Churches Association</p>
      </div>

      {/* Main Content */}
      <div style={{ maxWidth: '1900px', margin: '0 auto', padding: '60px 20px' }}>
        
        {/* History Section */}
        <section style={{ marginBottom: '80px' }}>
          <div style={{
            backgroundColor: '#f9f9f9',
            padding: '40px',
            borderRadius: '8px',
            borderLeft: '5px solid #ffd700'
          }}>
            <h2 style={{ color: '#003d82', fontSize: '32px', marginBottom: '20px' }}>History</h2>
            
            <blockquote style={{
              fontStyle: 'italic',
              color: '#666',
              borderLeft: '4px solid #0052b3',
              paddingLeft: '20px',
              marginBottom: '30px',
              fontSize: '16px'
            }}>
              "{ubcaContent.about.history.bibleText}"
              <div style={{ fontSize: '14px', marginTop: '10px' }}>— {ubcaContent.about.history.bibleVerse}</div>
            </blockquote>

            <div style={{
              lineHeight: '1.8',
              color: '#333',
              fontSize: '16px',
              whiteSpace: 'pre-wrap'
            }}>
              {ubcaContent.about.history.content}
            </div>
          </div>
        </section>

        {/* Vision & Mission Section */}
        <section>
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(2, 1fr)', gap: '40px' }}>
            {/* Vision */}
            <div style={{
              backgroundColor: '#e8f4f8',
              padding: '40px',
              borderRadius: '8px',
              borderTop: '4px solid #0052b3'
            }}>
              <h2 style={{ color: '#003d82', fontSize: '28px', marginBottom: '20px' }}>Our Vision</h2>
              <p style={{
                fontSize: '16px',
                lineHeight: '1.8',
                color: '#333'
              }}>
                {ubcaContent.about.vision}
              </p>
            </div>

            {/* Mission */}
            <div style={{
              backgroundColor: '#f0f8e8',
              padding: '40px',
              borderRadius: '8px',
              borderTop: '4px solid #2d5a4f'
            }}>
              <h2 style={{ color: '#003d82', fontSize: '28px', marginBottom: '20px' }}>Our Mission</h2>
              <p style={{
                fontSize: '16px',
                lineHeight: '1.8',
                color: '#333'
              }}>
                {ubcaContent.about.mission}
              </p>
            </div>
          </div>
        </section>
      </div>

      <Footer />
    </div>
  );
}
