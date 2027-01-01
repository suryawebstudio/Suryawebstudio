import type { Metadata } from "next";
import Script from "next/script";
import "./globals.css";

export const metadata: Metadata = {
  metadataBase: new URL("https://suryawebstudio.in"),
  title: "SuryaWebStudio | Websites, SEO & Marketing for Small Businesses",
  description: "SuryaWebStudio builds conversion-focused websites, SEO, lead generation, social media marketing, and WhatsApp automation for small businesses worldwide.",
  authors: [{ name: "SuryaWebStudio" }],
  alternates: { canonical: "/" },
  robots: { index: true, follow: true, "max-image-preview": "large" },
  openGraph: {
    type: "website",
    url: "https://suryawebstudio.in/",
    siteName: "SuryaWebStudio",
    title: "SuryaWebStudio | Websites that get you clients",
    description: "Conversion-focused websites, SEO, lead generation, social media marketing, and WhatsApp automation for small businesses.",
    images: [{ url: "/og-image.jpg", width: 1200, height: 630, alt: "SuryaWebStudio — Websites that get you clients" }],
  },
  twitter: {
    card: "summary_large_image",
    title: "SuryaWebStudio | Websites that get you clients",
    description: "Conversion-focused websites and marketing systems for small businesses worldwide.",
    images: ["/og-image.jpg"],
  },
  icons: { icon: "/favicon.ico", apple: "/apple-touch-icon.png" },
};


export default function RootLayout({ children }: Readonly<{ children: React.ReactNode }>) {
  return (
    <html lang="en">
      <head>
        <Script
          id="vtag-ai-js"
          async
          src="https://r2.leadsy.ai/tag.js"
          data-pid="kLDCKMKsLILfSGaJ"
          data-version="062024"
          strategy="beforeInteractive"
        />
        <link rel="preload" as="script" fetchPriority="high" href="/_next/static/chunks/webpack-a13dc376e877ad44.js" />
        <link rel="preload" as="script" fetchPriority="high" href="/_next/static/chunks/app/layout-1acf63fd0a7d0e1e.js" />
        <link rel="preload" as="script" fetchPriority="high" href="/_next/static/chunks/app/page-9f0dd8971705c867.js" />
      </head>
      <body>{children}</body>
    </html>
  );
}
