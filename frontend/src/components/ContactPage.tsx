import { ubcaContent } from '../data/ubcaContent';
import { Footer } from './Footer';
import { Header } from './Header';

export function ContactPage({ onShowAdmin, onNavigate }: { onShowAdmin?: () => void; onNavigate?: (page: string) => void }) {
  const registeredOffice = ubcaContent.contact.registeredOffice;
  const administrativeOffice = ubcaContent.contact.administrativeOffice;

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
        <h1 style={{ fontSize: '48px', marginBottom: '10px', fontWeight: 'bold' }}>Contact Us</h1>
        <p style={{ fontSize: '18px', opacity: 0.9 }}>Get in Touch with UBCA</p>
      </div>

      {/* Main Content */}
      <div style={{ maxWidth: '1900px', margin: '0 auto', padding: '60px 20px' }}>
        
        <div style={{
          display: 'grid',
          gridTemplateColumns: 'repeat(auto-fit, minmax(400px, 1fr))',
          gap: '40px',
          marginBottom: '60px'
        }}>
          {/* Registered Office */}
          <div style={{
            backgroundColor: '#f0f8ff',
            padding: '40px',
            borderRadius: '8px',
            borderLeft: '5px solid #ffd700',
            boxShadow: '0 2px 8px rgba(0,0,0,0.1)'
          }}>
            <h2 style={{ color: '#003d82', fontSize: '24px', marginBottom: '20px' }}>
              {registeredOffice.title}
            </h2>
            
            <div style={{ marginBottom: '20px', paddingBottom: '20px', borderBottom: '1px solid #ddd' }}>
              <p style={{ fontSize: '14px', color: '#666', margin: '0 0 5px 0' }}>Address:</p>
              <p style={{ fontSize: '15px', color: '#333', lineHeight: '1.6', margin: '0' }}>
                {registeredOffice.address}
              </p>
            </div>

            <div style={{ marginBottom: '20px', paddingBottom: '20px', borderBottom: '1px solid #ddd' }}>
              <p style={{ fontSize: '14px', color: '#666', margin: '0 0 5px 0' }}>Email:</p>
              <a
                href={`mailto:${registeredOffice.email}`}
                style={{
                  fontSize: '15px',
                  color: '#0052b3',
                  textDecoration: 'none',
                  fontWeight: '600'
                }}
                onMouseEnter={(e) => e.currentTarget.style.textDecoration = 'underline'}
                onMouseLeave={(e) => e.currentTarget.style.textDecoration = 'none'}
              >
                {registeredOffice.email}
              </a>
            </div>

            <div>
              <p style={{ fontSize: '14px', color: '#666', margin: '0 0 10px 0' }}>Phone:</p>
              {registeredOffice.phones.map((phone, index) => (
                <a
                  key={index}
                  href={`tel:${phone.replace(/\s/g, '')}`}
                  style={{
                    display: 'block',
                    fontSize: '15px',
                    color: '#0052b3',
                    textDecoration: 'none',
                    fontWeight: '600',
                    marginBottom: '8px'
                  }}
                  onMouseEnter={(e) => e.currentTarget.style.textDecoration = 'underline'}
                  onMouseLeave={(e) => e.currentTarget.style.textDecoration = 'none'}
                >
                  {phone}
                </a>
              ))}
            </div>
          </div>

          {/* Administrative Office */}
          <div style={{
            backgroundColor: '#fff9f0',
            padding: '40px',
            borderRadius: '8px',
            borderLeft: '5px solid #ffd700',
            boxShadow: '0 2px 8px rgba(0,0,0,0.1)'
          }}>
            <h2 style={{ color: '#003d82', fontSize: '24px', marginBottom: '20px' }}>
              {administrativeOffice.title}
            </h2>
            
            <div style={{ marginBottom: '20px', paddingBottom: '20px', borderBottom: '1px solid #ddd' }}>
              <p style={{ fontSize: '14px', color: '#666', margin: '0 0 5px 0' }}>Address:</p>
              <p style={{ fontSize: '15px', color: '#333', lineHeight: '1.6', margin: '0' }}>
                {administrativeOffice.address}
              </p>
            </div>

            <div style={{ marginBottom: '20px', paddingBottom: '20px', borderBottom: '1px solid #ddd' }}>
              <p style={{ fontSize: '14px', color: '#666', margin: '0 0 5px 0' }}>Email:</p>
              <a
                href={`mailto:${administrativeOffice.email}`}
                style={{
                  fontSize: '15px',
                  color: '#0052b3',
                  textDecoration: 'none',
                  fontWeight: '600'
                }}
                onMouseEnter={(e) => e.currentTarget.style.textDecoration = 'underline'}
                onMouseLeave={(e) => e.currentTarget.style.textDecoration = 'none'}
              >
                {administrativeOffice.email}
              </a>
            </div>

            <div>
              <p style={{ fontSize: '14px', color: '#666', margin: '0 0 10px 0' }}>Phone:</p>
              {administrativeOffice.phones.map((phone, index) => (
                <a
                  key={index}
                  href={`tel:${phone.replace(/\s/g, '')}`}
                  style={{
                    display: 'block',
                    fontSize: '15px',
                    color: '#0052b3',
                    textDecoration: 'none',
                    fontWeight: '600',
                    marginBottom: '8px'
                  }}
                  onMouseEnter={(e) => e.currentTarget.style.textDecoration = 'underline'}
                  onMouseLeave={(e) => e.currentTarget.style.textDecoration = 'none'}
                >
                  {phone}
                </a>
              ))}
            </div>
          </div>
        </div>

        {/* Contact Form Info */}
        <section style={{
          backgroundColor: '#f5f5f5',
          padding: '40px',
          borderRadius: '8px',
          textAlign: 'center'
        }}>
          <h2 style={{ color: '#003d82', fontSize: '28px', marginBottom: '20px' }}>Send us a Message</h2>
          <p style={{ fontSize: '16px', color: '#666', lineHeight: '1.8', maxWidth: '600px', marginLeft: 'auto', marginRight: 'auto', marginBottom: '0' }}>
            For inquiries, support, or more information about UBCA's ministries and programs, please use the contact information above. We look forward to hearing from you and connecting with you in ministry.
          </p>
        </section>
      </div>

      <Footer />
    </div>
  );
}
