import { ubcaContent } from '../data/ubcaContent';
import { Footer } from './Footer';
import { Header } from './Header';

export function GalleryPage({ onShowAdmin, onNavigate }: { onShowAdmin?: () => void; onNavigate?: (page: string) => void }) {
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
        <h1 style={{ fontSize: '48px', marginBottom: '10px', fontWeight: 'bold' }}>Gallery</h1>
        <p style={{ fontSize: '18px', opacity: 0.9 }}>Photos & Videos from UBCA Events</p>
      </div>

      {/* Main Content */}
      <div style={{ maxWidth: '1900px', margin: '0 auto', padding: '60px 20px' }}>
        
        <div style={{
          backgroundColor: '#f9f9f9',
          padding: '50px',
          borderRadius: '8px',
          border: '2px dashed #ccc',
          textAlign: 'center'
        }}>
          <h2 style={{ color: '#003d82', fontSize: '28px', marginBottom: '15px' }}>Coming Soon</h2>
          <p style={{ fontSize: '16px', color: '#666', lineHeight: '1.8', marginBottom: '20px' }}>
            {ubcaContent.gallery.description}
          </p>
          
          <div style={{
            display: 'grid',
            gridTemplateColumns: 'repeat(auto-fit, minmax(200px, 1fr))',
            gap: '20px',
            marginTop: '30px'
          }}>
            {ubcaContent.gallery.categories.map((category, index) => (
              <div
                key={index}
                style={{
                  backgroundColor: 'white',
                  padding: '20px',
                  borderRadius: '6px',
                  border: '1px solid #ddd',
                  boxShadow: '0 2px 4px rgba(0,0,0,0.05)'
                }}
              >
                <h3 style={{ color: '#0052b3', fontSize: '18px', margin: '0' }}>
                  {category}
                </h3>
              </div>
            ))}
          </div>

          <p style={{
            marginTop: '30px',
            fontSize: '14px',
            color: '#999',
            fontStyle: 'italic'
          }}>
            Photo and video gallery showcasing UBCA activities, events, and ministry moments. Check back soon for exciting visual content.
          </p>
        </div>
      </div>

      <Footer />
    </div>
  );
}
