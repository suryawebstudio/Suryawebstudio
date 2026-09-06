"use client";

import { useEffect } from "react";

export default function SiteClient() {
  useEffect(() => {
    document.documentElement.classList.add("js");
    const year = document.getElementById("year");
    if (year) year.textContent = String(new Date().getFullYear());

    const navToggle = document.querySelector<HTMLElement>(".nav-toggle");
    const mobileMenu = document.getElementById("mobile-menu");
    const closeMenu = () => {
      navToggle?.setAttribute("aria-expanded", "false");
      mobileMenu?.classList.remove("is-open");
    };
    navToggle?.addEventListener("click", () => {
      const open = navToggle.getAttribute("aria-expanded") === "true";
      navToggle.setAttribute("aria-expanded", String(!open));
      mobileMenu?.classList.toggle("is-open", !open);
    });
    mobileMenu?.querySelectorAll("a").forEach((a) => a.addEventListener("click", closeMenu));
    const escape = (event: KeyboardEvent) => { if (event.key === "Escape") closeMenu(); };
    document.addEventListener("keydown", escape);

    const wireAccordion = (rootSelector: string, rowSelector: string, triggerSelector: string, panelSelector: string, exclusive: boolean) => {
      const root = document.querySelector(rootSelector);
      if (!root) return;
      const rows = Array.from(root.querySelectorAll<HTMLElement>(rowSelector));
      rows.forEach((row) => {
        const trigger = row.querySelector<HTMLElement>(triggerSelector);
        const panel = row.querySelector<HTMLElement>(panelSelector);
        if (!trigger || !panel) return;
        trigger.addEventListener("click", () => {
          const isOpen = row.dataset.open === "true";
          if (exclusive) rows.filter((r) => r !== row).forEach((r) => {
            r.dataset.open = "false";
            r.querySelector<HTMLElement>(triggerSelector)?.setAttribute("aria-expanded", "false");
            const p = r.querySelector<HTMLElement>(panelSelector); if (p) p.style.maxHeight = "";
          });
          row.dataset.open = String(!isOpen);
          trigger.setAttribute("aria-expanded", String(!isOpen));
          panel.style.maxHeight = !isOpen ? `${panel.scrollHeight}px` : "";
        });
      });
    };
    wireAccordion("#services-ledger", ".service-row", ".service-row__head", ".service-row__panel", false);
    wireAccordion("#faq", ".faq-item", ".faq-item__q", ".faq-item__panel", true);

    const reduce = window.matchMedia("(prefers-reduced-motion: reduce)").matches;
    const hero = document.querySelector<HTMLElement>(".hero");
    if (hero) {
      hero.querySelectorAll<HTMLElement>("[data-animate]").forEach((el, i) => { el.style.transitionDelay = reduce ? "0ms" : `${i * 70}ms`; });
      requestAnimationFrame(() => requestAnimationFrame(() => hero.classList.add("is-ready")));
    }

    const revealItems = document.querySelectorAll<HTMLElement>("[data-reveal], .why-row, .step, .work-card, .about__point, .faq-item");
    if ("IntersectionObserver" in window && !reduce) {
      const observer = new IntersectionObserver((entries, current) => entries.forEach((entry) => {
        if (entry.isIntersecting) { entry.target.classList.add("is-visible"); current.unobserve(entry.target); }
      }), { threshold: 0.12, rootMargin: "0px 0px -40px" });
      revealItems.forEach((el, i) => { el.setAttribute("data-reveal", el.getAttribute("data-reveal") || ""); el.style.transitionDelay = `${Math.min((i % 5) * 70, 280)}ms`; observer.observe(el); });
    } else revealItems.forEach((el) => el.classList.add("is-visible"));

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

    return () => { document.removeEventListener("keydown", escape); form?.removeEventListener("submit", submit); };
  }, []);
  return null;
}
