import { siteBody } from "./body";
import SiteClient from "./site-client";

const businessSchema = {
  "@context": "https://schema.org",
  "@type": "ProfessionalService",
  "@id": "https://suryawebstudio.in/#business",
  name: "SuryaWebStudio",
  url: "https://suryawebstudio.in/",
  description: "Conversion-focused websites, SEO, lead generation, social media marketing, and WhatsApp automation for small businesses.",
  email: "suryawebstudio@gmail.com",
  telephone: "+91 88756 85047",
  areaServed: ["United States", "Australia", "Europe", "Worldwide"],
  serviceType: ["Web Design", "Web Development", "Search Engine Optimization", "Lead Generation", "Social Media Marketing", "WhatsApp Automation"],
  priceRange: "$$",
  sameAs: ["https://wa.me/918875685047"],
};

const faqSchema = {
  "@context": "https://schema.org",
  "@type": "FAQPage",
  mainEntity: [
    { "@type": "Question", name: "Do you work with businesses outside India?", acceptedAnswer: { "@type": "Answer", text: "Yes. SuryaWebStudio works with small businesses in the US, Australia, Europe, and worldwide." } },
    { "@type": "Question", name: "Do I need to provide content and images?", acceptedAnswer: { "@type": "Answer", text: "Clients can provide their content and images, or SuryaWebStudio can help with copy and sourcing stock images as part of the project scope." } },
    { "@type": "Question", name: "Can you handle both web and social media?", acceptedAnswer: { "@type": "Answer", text: "Yes. Website and social media services can be bundled into a practical marketing package." } },
    { "@type": "Question", name: "Can you automate WhatsApp for my business?", acceptedAnswer: { "@type": "Answer", text: "Yes. WhatsApp workflows can support lead capture, FAQs, appointment booking, reminders, follow-ups, and escalation to a person." } },
  ],
};


export default function Home() {
  return <>
    <div dangerouslySetInnerHTML={{ __html: siteBody }} />
    <script type="application/ld+json" dangerouslySetInnerHTML={{ __html: JSON.stringify(businessSchema) }} />
    <script type="application/ld+json" dangerouslySetInnerHTML={{ __html: JSON.stringify(faqSchema) }} />
    <SiteClient />
  </>;
}
