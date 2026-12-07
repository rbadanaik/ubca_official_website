import { ubcaContent } from '../data/ubcaContent';
import { Footer } from './Footer';
import { Header } from './Header';

export function ProjectsPage({ onShowAdmin, onNavigate }: { onShowAdmin?: () => void; onNavigate?: (page: string) => void }) {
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
        <h1 style={{ fontSize: '48px', marginBottom: '10px', fontWeight: 'bold' }}>Our Projects</h1>
        <p style={{ fontSize: '18px', opacity: 0.9 }}>Making a Difference in Communities</p>
      </div>

      {/* Main Content */}
      <div style={{ maxWidth: '1900px', margin: '0 auto', padding: '60px 20px' }}>
        
        {/* Education Support Project */}
        <section style={{ marginBottom: '60px' }}>
          <div style={{
            backgroundColor: '#e8f5e9',
            padding: '40px',
            borderRadius: '8px',
            borderLeft: '5px solid #4caf50'
          }}>
            <h2 style={{ color: '#003d82', fontSize: '28px', marginBottom: '10px' }}>
              {ubcaContent.projects.educationSupport.name}
            </h2>
            <p style={{ color: '#666', fontSize: '14px', fontStyle: 'italic', marginBottom: '10px' }}>
              {ubcaContent.projects.educationSupport.nameOdia}
            </p>
            <p style={{ color: '#0052b3', fontSize: '14px', fontWeight: '600', marginBottom: '20px' }}>
              Supported by: {ubcaContent.projects.educationSupport.supportedBy}
            </p>
            <div style={{
              lineHeight: '1.8',
              color: '#333',
              fontSize: '15px',
              whiteSpace: 'pre-wrap'
            }}>
              {ubcaContent.projects.educationSupport.content}
            </div>
          </div>
        </section>

        {/* Computer Education Project */}
        <section>
          <div style={{
            backgroundColor: '#e1f5ff',
            padding: '40px',
            borderRadius: '8px',
            borderLeft: '5px solid #2196f3'
          }}>
            <h2 style={{ color: '#003d82', fontSize: '28px', marginBottom: '10px' }}>
              {ubcaContent.projects.computerEducation.name}
            </h2>
            <p style={{ color: '#666', fontSize: '14px', fontStyle: 'italic', marginBottom: '10px' }}>
              {ubcaContent.projects.computerEducation.nameOdia}
            </p>
            <p style={{ color: '#0052b3', fontSize: '14px', fontWeight: '600', marginBottom: '20px' }}>
              Supported by: {ubcaContent.projects.computerEducation.supportedBy}
            </p>

            {/* Key Statistics */}
            <div style={{
              display: 'grid',
              gridTemplateColumns: 'repeat(auto-fit, minmax(200px, 1fr))',
              gap: '20px',
              marginBottom: '30px'
            }}>
              <div style={{
                backgroundColor: 'white',
                padding: '15px',
                borderRadius: '4px',
                textAlign: 'center',
                border: '1px solid #90caf9'
              }}>
                <p style={{ fontSize: '24px', fontWeight: 'bold', color: '#2196f3', margin: '0' }}>
                  {ubcaContent.projects.computerEducation.trainingCentres.length}
                </p>
                <p style={{ fontSize: '14px', color: '#666', margin: '5px 0 0 0' }}>Training Centres</p>
              </div>
              <div style={{
                backgroundColor: 'white',
                padding: '15px',
                borderRadius: '4px',
                textAlign: 'center',
                border: '1px solid #90caf9'
              }}>
                <p style={{ fontSize: '24px', fontWeight: 'bold', color: '#2196f3', margin: '0' }}>
                  400+
                </p>
                <p style={{ fontSize: '14px', color: '#666', margin: '5px 0 0 0' }}>Students Trained</p>
              </div>
            </div>

            {/* Training Centres */}
            <div style={{ marginBottom: '30px' }}>
              <h3 style={{ color: '#1976d2', fontSize: '16px', marginBottom: '15px' }}>Training Centres Locations:</h3>
              <div style={{
                display: 'grid',
                gridTemplateColumns: 'repeat(auto-fit, minmax(150px, 1fr))',
                gap: '10px'
              }}>
                {ubcaContent.projects.computerEducation.trainingCentres.map((centre, index) => (
                  <div
                    key={index}
                    style={{
                      backgroundColor: 'white',
                      padding: '10px 15px',
                      borderRadius: '4px',
                      border: '1px solid #90caf9',
                      fontSize: '14px',
                      color: '#333'
                    }}
                  >
                    • {centre}
                  </div>
                ))}
              </div>
            </div>

            {/* Full Content */}
            <div style={{
              lineHeight: '1.8',
              color: '#333',
              fontSize: '15px',
              whiteSpace: 'pre-wrap',
              marginTop: '30px',
              paddingTop: '30px',
              borderTop: '1px solid rgba(0,0,0,0.1)'
            }}>
              {ubcaContent.projects.computerEducation.content}
            </div>
          </div>
        </section>
      </div>

      <Footer />
    </div>
  );
}
