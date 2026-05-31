export enum Platform {
  WHATSAPP = 'WHATSAPP',
  TELEGRAM = 'TELEGRAM',
  SNAPCHAT = 'SNAPCHAT',
  SMS = 'SMS',
}

export interface ChatItem {
  id: number;
  senderName: string;
  lastMessage: string;
  timestamp: number;
  platform: Platform;
  unreadCount: number;
}
