interface FooterProps {
  phoneNumber?: string;
  email?: string;
  address?: string;
}

export function Footer({ 
  phoneNumber = '+91-9437 123456',
  email = 'ubcodisha@gmail.com',
  address = 'Near Old Indian Court, Paralakhemundi, Gajapati, Odisha - 761200'
}: FooterProps) {
  const currentYear = new Date().getFullYear();

  return (
    <footer className="footer">
      {/* Contact Info Row */}
      <div className="footer-contact">
        <div className="footer-contact-item">
          <span className="contact-icon">📍</span>
          <div>
            <strong>UBCA Headquarters</strong>
            <p>{address}</p>
          </div>
        </div>

        <div className="footer-contact-item">
          <span className="contact-icon">📞</span>
          <div>
            <strong>Phone</strong>
            <p>{phoneNumber}</p>
          </div>
        </div>

        <div className="footer-contact-item">
          <span className="contact-icon">✉️</span>
          <div>
            <strong>Email</strong>
            <p>{email}</p>
          </div>
        </div>
      </div>

      {/* Social Media */}
      <div className="footer-social">
        <span>Follow Us :</span>
        <a href="#facebook" title="Facebook" className="social-link">f</a>
        <a href="#youtube" title="YouTube" className="social-link">▶</a>
        <a href="#whatsapp" title="WhatsApp" className="social-link">W</a>
      </div>

      {/* Copyright */}
      <div className="footer-copyright">
        <p>© {currentYear} Utkal Baptist Churches Association (UBCA). All Rights Reserved. | Designed for the Glory of God</p>
      </div>

      {/* Tagline */}
      <div className="footer-tagline">
        <p><em>For His Glory, Forever...</em></p>
      </div>
    </footer>
  );
}
