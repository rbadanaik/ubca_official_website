import { ubcaContent } from '../data/ubcaContent';
import { Footer } from './Footer';
import { Header } from './Header';

export function ChurchesPage({ onShowAdmin, onNavigate }: { onShowAdmin?: () => void; onNavigate?: (page: string) => void }) {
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
        <h1 style={{ fontSize: '48px', marginBottom: '10px', fontWeight: 'bold' }}>Our Churches</h1>
        <p style={{ fontSize: '18px', opacity: 0.9 }}>35 Main Line Churches and 120+ Branch Churches</p>
      </div>

      {/* Main Content */}
      <div style={{ maxWidth: '1900px', margin: '0 auto', padding: '60px 20px' }}>
        
        {/* Main Line Churches Section */}
        <section style={{ marginBottom: '80px' }}>
          <h2 style={{ color: '#003d82', fontSize: '32px', marginBottom: '30px' }}>Main Line Churches</h2>
          <div style={{
            display: 'grid',
            gridTemplateColumns: 'repeat(auto-fit, minmax(300px, 1fr))',
            gap: '20px'
          }}>
            {ubcaContent.churches.mainLineChurches.map((church) => (
              <div
                key={church.slNo}
                style={{
                  backgroundColor: 'white',
                  border: '1px solid #ddd',
                  borderRadius: '6px',
                  padding: '20px',
                  boxShadow: '0 2px 4px rgba(0,0,0,0.05)',
                  transition: 'all 0.3s',
                  cursor: 'pointer',
                  display: 'flex',
                  alignItems: 'center',
                  gap: '15px'
                }}
                onMouseEnter={(e) => {
                  e.currentTarget.style.boxShadow = '0 4px 12px rgba(0,0,0,0.1)';
                  e.currentTarget.style.borderColor = '#ffd700';
                }}
                onMouseLeave={(e) => {
                  e.currentTarget.style.boxShadow = '0 2px 4px rgba(0,0,0,0.05)';
                  e.currentTarget.style.borderColor = '#ddd';
                }}
              >
                <span style={{
                  display: 'flex',
                  alignItems: 'center',
                  justifyContent: 'center',
                  width: '40px',
                  height: '40px',
                  backgroundColor: '#003d82',
                  color: 'white',
                  borderRadius: '50%',
                  fontWeight: 'bold',
                  fontSize: '14px'
                }}>
                  {church.slNo}
                </span>
                <div>
                  <p style={{ color: '#333', fontWeight: '600', margin: '0' }}>
                    {church.name}
                  </p>
                </div>
              </div>
            ))}
          </div>
        </section>

        {/* Branch Churches Section */}
        <section>
          <h2 style={{ color: '#003d82', fontSize: '32px', marginBottom: '30px' }}>Branch Churches</h2>
          <div style={{
            backgroundColor: '#f9f9f9',
            padding: '40px',
            borderRadius: '8px',
            borderLeft: '5px solid #ffd700'
          }}>
            <div style={{
              display: 'grid',
              gridTemplateColumns: 'repeat(auto-fit, minmax(200px, 1fr))',
              gap: '20px'
            }}>
              {ubcaContent.churches.branchChurches.map((church, index) => (
                <div
                  key={index}
                  style={{
                    padding: '15px',
                    backgroundColor: 'white',
                    borderRadius: '4px',
                    border: '1px solid #e0e0e0',
                    fontSize: '14px',
                    color: '#333'
                  }}
                >
                  {church}
                </div>
              ))}
            </div>
            <p style={{
              marginTop: '30px',
              color: '#666',
              fontSize: '14px',
              fontStyle: 'italic'
            }}>
              Total: {ubcaContent.churches.branchChurches.length} branch churches across Gajapati, Konark, and Titlagada
            </p>
          </div>
        </section>
      </div>

      <Footer />
    </div>
  );
}
