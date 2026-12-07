interface HeroProps {
  onKnowMore?: () => void;
}

export function HeroSection({ onKnowMore }: HeroProps) {
  return (
    <section className="hero-section" style={{backgroundImage: 'url(/hero-image.png)'}}>
    </section>
  );
}
