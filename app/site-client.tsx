"use client";

import { useEffect } from "react";

export default function SiteClient() {
  useEffect(() => {
    const year = document.getElementById("year");
    if (year) year.textContent = String(new Date().getFullYear());

    // Lazy-load hero background video when it enters the viewport
    const video = document.querySelector<HTMLVideoElement>(".ambient-bg__video");
    const poster = document.querySelector<HTMLElement>(".ambient-bg__poster");
    if (video && poster) {
      const observer = new IntersectionObserver(
        ([entry]) => {
          if (!entry.isIntersecting) return;
          poster.style.display = "none";
          video.style.display = "";
          video.play().catch(() => {});
          observer.disconnect();
        },
        { rootMargin: "200px" }
      );
      observer.observe(video.closest(".ambient-bg") || video);
    }

    const form = document.getElementById("contact-form") as HTMLFormElement | null;
    const submit = (event: Event) => {
      event.preventDefault();
      if (!form) return;
      const data = new FormData(form);
      const business = String(data.get("business") || "").trim();
      const body = `Name: ${String(data.get("name") || "").trim()}\nBusiness: ${business}\n\n${String(data.get("need") || "").trim()}`;
      window.location.href = `mailto:suryawebstudio@gmail.com?subject=${encodeURIComponent(`Project enquiry from ${business}`)}&body=${encodeURIComponent(body)}`;
    };
    form?.addEventListener("submit", submit);

    return () => { form?.removeEventListener("submit", submit); };
  }, []);
  return null;
}
