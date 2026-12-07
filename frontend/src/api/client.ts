// API base URL configuration
export const API_BASE_URL = 'http://localhost:8080/api/v1';
export const PUBLIC_API = `${API_BASE_URL}/public`;

// Type definitions for API responses
export interface WebsiteSettings {
  id: string;
  taglineEnglish: string;
  taglineOdia: string;
  phoneNumber: string;
  emailAddress: string;
  copyrightText: string;
  logoUrl: string | null;
  facebookUrl: string | null;
  youtubeUrl: string | null;
  whatsappNumber: string | null;
}

export interface LeadershipMessage {
  id: string;
  messageType: 'PRESIDENT' | 'GENERAL_SECRETARY';
  personName: string;
  designation: string;
  messageEnglish: string;
  messageOdia: string;
  scriptureReference: string;
  displayOrder: number;
  publishedAt: string;
}

export interface Ministry {
  id: string;
  slug: string;
  titleEnglish: string;
  titleOdia: string;
  descriptionEnglish: string;
  descriptionOdia: string;
  category: string;
  displayOrder: number;
  imageUrl: string | null;
  isPublished: boolean;
  publishedAt: string;
}

export interface Project {
  id: string;
  slug: string;
  titleEnglish: string;
  titleOdia: string;
  descriptionEnglish: string;
  descriptionOdia: string;
  supportingPartner: string | null;
  locations: string;
  imageUrl: string | null;
  metrics: string;
  metricsDate: string;
  startDate: string;
  endDate: string | null;
  isPublished: boolean;
  publishedAt: string;
}

export interface Church {
  id: string;
  nameEnglish: string;
  nameOdia: string;
  churchType: 'MAIN_LINE' | 'BRANCH';
  location: string;
  locationOdia: string;
  description: string;
  descriptionOdia: string;
  phoneNumber: string;
  emailAddress: string;
  isPublicVisible: boolean;
  imageUrl: string | null;
  isPublished: boolean;
  publishedAt: string;
}

export interface PublicPage {
  id: string;
  slug: string;
  titleEnglish: string;
  titleOdia: string;
  contentEnglish: string;
  contentOdia: string;
  heroImageUrl: string | null;
  isPublished: boolean;
  publishedAt: string;
}

export interface ContactFormData {
  name: string;
  email: string;
  phone: string;
  subject: string;
  message: string;
}

// API Client Service
export const apiClient = {
  // Health check
  health: async () => {
    const response = await fetch(`${PUBLIC_API}/health`);
    return response.json();
  },

  // Website Settings
  getSettings: async (): Promise<WebsiteSettings> => {
    const response = await fetch(`${PUBLIC_API}/settings`);
    if (!response.ok) throw new Error('Failed to fetch settings');
    return response.json();
  },

  // Leadership Messages
  getMessages: async (): Promise<LeadershipMessage[]> => {
    const response = await fetch(`${PUBLIC_API}/messages`);
    if (!response.ok) throw new Error('Failed to fetch messages');
    return response.json();
  },

  // Ministries
  getMinistries: async (): Promise<Ministry[]> => {
    const response = await fetch(`${PUBLIC_API}/ministries`);
    if (!response.ok) throw new Error('Failed to fetch ministries');
    return response.json();
  },

  getMinistry: async (slug: string): Promise<Ministry> => {
    const response = await fetch(`${PUBLIC_API}/ministries/${slug}`);
    if (!response.ok) throw new Error('Failed to fetch ministry');
    return response.json();
  },

  // Projects
  getProjects: async (): Promise<Project[]> => {
    const response = await fetch(`${PUBLIC_API}/projects`);
    if (!response.ok) throw new Error('Failed to fetch projects');
    return response.json();
  },

  getProject: async (slug: string): Promise<Project> => {
    const response = await fetch(`${PUBLIC_API}/projects/${slug}`);
    if (!response.ok) throw new Error('Failed to fetch project');
    return response.json();
  },

  // Churches
  getChurches: async (page = 0, size = 20): Promise<{ content: Church[]; numberOfElements: number }> => {
    const response = await fetch(`${PUBLIC_API}/churches?page=${page}&size=${size}`);
    if (!response.ok) throw new Error('Failed to fetch churches');
    return response.json();
  },

  searchChurches: async (query: string): Promise<Church[]> => {
    const response = await fetch(`${PUBLIC_API}/search?query=${encodeURIComponent(query)}`);
    if (!response.ok) throw new Error('Failed to search churches');
    const result = await response.json();
    return result.churches || [];
  },

  // Association Pages
  getAssociation: async (): Promise<PublicPage> => {
    const response = await fetch(`${PUBLIC_API}/association`);
    if (!response.ok) throw new Error('Failed to fetch association info');
    return response.json();
  },

  // Home composite (all data for home page)
  getHome: async () => {
    const response = await fetch(`${PUBLIC_API}/home`);
    if (!response.ok) throw new Error('Failed to fetch home data');
    return response.json();
  },

  // Contact
  getContactInfo: async () => {
    const response = await fetch(`${PUBLIC_API}/contact`);
    if (!response.ok) throw new Error('Failed to fetch contact info');
    return response.json();
  },

  submitContact: async (data: ContactFormData): Promise<{ message: string }> => {
    const params = new URLSearchParams();
    params.append('name', data.name);
    params.append('email', data.email);
    params.append('phone', data.phone);
    params.append('subject', data.subject);
    params.append('message', data.message);

    const response = await fetch(`${PUBLIC_API}/contact/submit`, {
      method: 'POST',
      body: params,
    });
    if (!response.ok) throw new Error('Failed to submit contact form');
    return response.json();
  },
};
