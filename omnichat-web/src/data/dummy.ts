import { ChatItem, Platform } from '../types';

export const dummyChats: ChatItem[] = [
  {
    id: 1,
    senderName: 'Alice',
    lastMessage: 'Hey there! (Web)',
    timestamp: 1731500000000, // Fixed timestamp to prevent hydration mismatch
    platform: Platform.WHATSAPP,
    unreadCount: 1,
  },
  {
    id: 2,
    senderName: 'Bob',
    lastMessage: 'See you later (Web)',
    timestamp: 1731500000000 - 400000,
    platform: Platform.TELEGRAM,
    unreadCount: 0,
  },
  {
    id: 3,
    senderName: 'Charlie',
    lastMessage: 'Check this out! (Web)',
    timestamp: 1731500000000 - 900000,
    platform: Platform.SNAPCHAT,
    unreadCount: 2,
  },
  {
    id: 4,
    senderName: 'David',
    lastMessage: 'Got the SMS (Web)',
    timestamp: 1731500000000 - 1900000,
    platform: Platform.SMS,
    unreadCount: 0,
  },
];
