'use client';

import React, { useState, useEffect } from 'react';
import { ChatItem } from '../types';

interface ChatListProps {
  chats: ChatItem[];
}

export const ChatList: React.FC<ChatListProps> = ({ chats }) => {
  const [isMounted, setIsMounted] = useState(false);

  useEffect(() => {
    setIsMounted(true);
  }, []);

  return (
    <div className="flex-1 overflow-y-auto">
      {chats.map((chat) => (
        <div key={`${chat.platform}_${chat.id}`} className="p-4 border-b border-gray-100 hover:bg-gray-50 transition-colors">
          <div className="flex justify-between items-start">
            <div>
              <span className="text-xs font-bold text-blue-500 uppercase tracking-wide">
                {chat.platform}
              </span>
              <h3 className="text-lg font-semibold text-gray-900">{chat.senderName}</h3>
              <p className="text-sm text-gray-600 truncate">{chat.lastMessage}</p>
            </div>
            <div className="flex flex-col items-end">
              <span className="text-xs text-gray-400">
                {isMounted ? new Date(chat.timestamp).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' }) : '--:--'}
              </span>
              {chat.unreadCount > 0 && (
                <span className="mt-1 bg-blue-600 text-white text-[10px] font-bold px-1.5 py-0.5 rounded-full">
                  {chat.unreadCount}
                </span>
              )}
            </div>
          </div>
        </div>
      ))}
    </div>
  );
};
