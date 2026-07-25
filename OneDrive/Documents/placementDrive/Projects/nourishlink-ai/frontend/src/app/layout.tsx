import './globals.css';
import type { Metadata } from 'next';

export const metadata: Metadata = {
  title: 'NourishLink AI — Every Meal Matters | Food Rescue & Redistribution Platform',
  description: 'Enterprise AI-powered SaaS marketplace connecting restaurants, sponsors, NGOs, and delivery partners to eliminate edible food waste.',
};

export default function RootLayout({
  children,
}: {
  children: React.ReactNode;
}) {
  return (
    <html lang="en" className="dark">
      <body className="bg-slate-950 text-slate-100 min-h-screen flex flex-col antialiased">
        {children}
      </body>
    </html>
  );
}
