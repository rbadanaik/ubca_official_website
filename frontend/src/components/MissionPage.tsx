import { ubcaContent } from '../data/ubcaContent';
import { Footer } from './Footer';
import { Header } from './Header';

export function MissionPage({ onShowAdmin, onNavigate }: { onShowAdmin?: () => void; onNavigate?: (page: string) => void }) {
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
        <h1 style={{ fontSize: '48px', marginBottom: '10px', fontWeight: 'bold' }}>Mission & Outreach</h1>
        <p style={{ fontSize: '18px', opacity: 0.9 }}>Sharing the Gospel, Reaching Communities</p>
      </div>

      {/* Main Content */}
      <div style={{ maxWidth: '1900px', margin: '0 auto', padding: '60px 20px' }}>
        
        <section>
          <div style={{
            backgroundColor: '#f5f5f5',
            padding: '50px',
            borderRadius: '8px',
            borderLeft: '5px solid #ffd700'
          }}>
            <h2 style={{ color: '#003d82', fontSize: '32px', marginBottom: '30px', textAlign: 'center' }}>
              {ubcaContent.missionOutreach.title}
            </h2>
            
            <div style={{
              lineHeight: '1.9',
              color: '#333',
              fontSize: '16px',
              whiteSpace: 'pre-wrap'
            }}>
              {ubcaContent.missionOutreach.content}
            </div>

            {/* Key Points */}
            <div style={{
              marginTop: '40px',
              paddingTop: '40px',
              borderTop: '2px solid #ddd'
            }}>
              <h3 style={{ color: '#0052b3', fontSize: '20px', marginBottom: '20px' }}>Key Focus Areas:</h3>
              <div style={{
                display: 'grid',
                gridTemplateColumns: 'repeat(auto-fit, minmax(250px, 1fr))',
                gap: '20px'
              }}>
                <div style={{
                  backgroundColor: 'white',
                  padding: '20px',
                  borderRadius: '6px',
                  boxShadow: '0 2px 4px rgba(0,0,0,0.05)',
                  borderTop: '4px solid #ffd700'
                }}>
                  <h4 style={{ color: '#003d82', margin: '0 0 10px 0' }}>Gospel Proclamation</h4>
                  <p style={{ fontSize: '14px', color: '#666', margin: '0' }}>Personal evangelism and community outreach programs sharing the message of Jesus Christ</p>
                </div>

                <div style={{
                  backgroundColor: 'white',
                  padding: '20px',
                  borderRadius: '6px',
                  boxShadow: '0 2px 4px rgba(0,0,0,0.05)',
                  borderTop: '4px solid #ffd700'
                }}>
                  <h4 style={{ color: '#003d82', margin: '0 0 10px 0' }}>Mission Fields</h4>
                  <p style={{ fontSize: '14px', color: '#666', margin: '0' }}>Active ministry in Gosani, Gunupur, Mohana, and other unreached communities</p>
                </div>

                <div style={{
                  backgroundColor: 'white',
                  padding: '20px',
                  borderRadius: '6px',
                  boxShadow: '0 2px 4px rgba(0,0,0,0.05)',
                  borderTop: '4px solid #ffd700'
                }}>
                  <h4 style={{ color: '#003d82', margin: '0 0 10px 0' }}>Leadership Development</h4>
                  <p style={{ fontSize: '14px', color: '#666', margin: '0' }}>Training and empowering local Christian leaders to lead new congregations</p>
                </div>

                <div style={{
                  backgroundColor: 'white',
                  padding: '20px',
                  borderRadius: '6px',
                  boxShadow: '0 2px 4px rgba(0,0,0,0.05)',
                  borderTop: '4px solid #ffd700'
                }}>
                  <h4 style={{ color: '#003d82', margin: '0 0 10px 0' }}>Discipleship Programs</h4>
                  <p style={{ fontSize: '14px', color: '#666', margin: '0' }}>Bible studies and discipleship initiatives to strengthen new believers</p>
                </div>

                <div style={{
                  backgroundColor: 'white',
                  padding: '20px',
                  borderRadius: '6px',
                  boxShadow: '0 2px 4px rgba(0,0,0,0.05)',
                  borderTop: '4px solid #ffd700'
                }}>
                  <h4 style={{ color: '#003d82', margin: '0 0 10px 0' }}>Church Planting</h4>
                  <p style={{ fontSize: '14px', color: '#666', margin: '0' }}>Establishing new house churches and congregations in unreached areas</p>
                </div>

                <div style={{
                  backgroundColor: 'white',
                  padding: '20px',
                  borderRadius: '6px',
                  boxShadow: '0 2px 4px rgba(0,0,0,0.05)',
                  borderTop: '4px solid #ffd700'
                }}>
                  <h4 style={{ color: '#003d82', margin: '0 0 10px 0' }}>Paid Evangelists</h4>
                  <p style={{ fontSize: '14px', color: '#666', margin: '0' }}>Nine dedicated evangelists serving full-time in mission fields</p>
                </div>
              </div>
            </div>

            {/* Mission Statement Box */}
            <div style={{
              marginTop: '40px',
              backgroundColor: '#fff9f0',
              padding: '30px',
              borderRadius: '6px',
              borderLeft: '4px solid #0052b3',
              textAlign: 'center'
            }}>
              <p style={{
                fontSize: '16px',
                fontStyle: 'italic',
                color: '#333',
                lineHeight: '1.8',
                margin: '0'
              }}>
                "Go or Send" - Encouraging believers to either go and share the Gospel<br/>
                or to support those who are called to go.
              </p>
            </div>
          </div>
        </section>
      </div>

      <Footer />
    </div>
  );
}
