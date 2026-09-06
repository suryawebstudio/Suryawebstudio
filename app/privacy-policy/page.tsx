import "../legal.css";
import type { Metadata } from "next";

export const metadata: Metadata = {
  title: "Privacy Policy | SuryaWebStudio",
  description: "Privacy Policy for the SuryaWebStudio website and services.",
  alternates: { canonical: "/privacy-policy" },
  robots: { index: true, follow: true },
};

export default function PrivacyPolicyPage() {
  return <div className="legal-page">
    <a className="legal-skip" href="#legal-content">Skip to content</a>
    <nav className="legal-nav" aria-label="Legal page navigation"><a className="legal-logo" href="/"><span>Surya</span>WebStudio</a><a className="legal-back" href="/">← Back to website</a></nav>
    <main className="legal-main" id="legal-content">
      <div className="legal-label">Legal information</div><h1>Privacy Policy</h1>
      <p className="legal-intro">SuryaWebStudio respects your privacy and is committed to handling personal information responsibly.</p><div className="legal-updated">Last updated: September 6, 2026</div>
      <h2>1. Who we are</h2><p>This website is operated by <strong>SuryaWebStudio</strong>, an India-based freelance studio providing web development, web design, SEO, lead generation, social media marketing, and WhatsApp automation services.</p><p>For privacy questions or requests, contact <a href="mailto:suryawebstudio@gmail.com">suryawebstudio@gmail.com</a> or message <a href="https://wa.me/918875685047" target="_blank" rel="noopener noreferrer">+91 88756 85047 on WhatsApp</a>.</p>
      <h2>2. Information you provide</h2><p>You may choose to provide your name, business name, email address, phone number, project requirements, budget information, and other details when you contact us, request a quote, or discuss a project.</p><p>The website’s contact form uses your device’s email application. Submitting the form opens a pre-filled email addressed to <a href="mailto:suryawebstudio@gmail.com">suryawebstudio@gmail.com</a>. No form-processing service receives the information through this website. The information is transmitted only if you choose to send the email.</p>
      <h2>3. Information collected automatically</h2><p>Hosting, security, browser, or network infrastructure may process limited technical information such as your IP address, browser type, device type, approximate location, referring page, and access time. This website does not intentionally operate advertising cookies or a tracking-pixel system.</p><p>The site may load fonts from Google Fonts. Your browser may request those font files from Google’s servers. Google may process technical information according to its own policies.</p>
      <h2>4. How we use information</h2><ul><li>To respond to enquiries and communicate about requested services.</li><li>To prepare proposals, quotations, timelines, and project plans.</li><li>To schedule calls and provide agreed services.</li><li>To maintain business records, protect the website, prevent abuse, and comply with legal obligations.</li><li>To improve the website and the way we communicate with potential and current clients.</li></ul><p>We do not sell personal information and do not use enquiry information for unrelated marketing unless you request it or applicable law permits it.</p>
      <h2>5. Email, WhatsApp, and service providers</h2><p>If you contact us by email, your message is processed by your email provider and by SuryaWebStudio. If you contact us through WhatsApp, the message is also processed by WhatsApp and its related service providers under their own policies.</p><p>We may use hosting, domain, cloud, email, scheduling, security, and communication providers to operate the website and deliver services. Those providers may process information only as needed to provide their services and under their own terms.</p>
      <h2>6. Retention and security</h2><p>We retain information only for as long as reasonably necessary to respond to you, consider or deliver a project, maintain business records, resolve disputes, and meet legal or accounting requirements.</p><p>We use reasonable administrative and technical safeguards, but no internet transmission or storage system is completely secure. Please do not send passwords, payment-card information, government identification numbers, or other highly sensitive information through email, WhatsApp, or this website.</p>
      <h2>7. International processing</h2><p>SuryaWebStudio is based in India and works with clients and providers in other countries. Information may therefore be processed outside the country where you live, including in countries with different data-protection rules. Where required, we will take steps required by applicable law for such transfers.</p>
      <h2>8. Your choices and rights</h2><p>Depending on where you live and the law that applies, you may have rights to request access to, correction of, deletion of, or restriction of processing of your personal information. You may also have rights to object, withdraw consent, or request a copy of information you provided.</p><p>Send a request to <a href="mailto:suryawebstudio@gmail.com?subject=Privacy%20Request">suryawebstudio@gmail.com</a> with the subject “Privacy Request.” We may need to verify your identity before responding.</p>
      <h2>9. Children and external links</h2><p>This website is intended for businesses and adults. We do not knowingly request personal information from children. The website may link to WhatsApp, portfolio pages, or other external websites. We are not responsible for their privacy practices, security, or content.</p>
      <h2>10. Changes to this policy</h2><p>We may update this policy when the website, services, technologies, or legal obligations change. The revised version will be posted on this page with a new “Last updated” date.</p>
      <h2>11. Contact</h2><div className="legal-card"><p><strong>SuryaWebStudio</strong><br />Email: <a href="mailto:suryawebstudio@gmail.com">suryawebstudio@gmail.com</a><br />WhatsApp: <a href="https://wa.me/918875685047" target="_blank" rel="noopener noreferrer">+91 88756 85047</a><br />Website: <a href="https://suryawebstudio.in" target="_blank" rel="noopener noreferrer">suryawebstudio.in</a></p></div>
    </main>
    <footer className="legal-footer">© 2026 SuryaWebStudio · <a href="/">Return to website</a> · <a href="/terms-and-conditions">Terms and Conditions</a></footer>
  </div>;
}
