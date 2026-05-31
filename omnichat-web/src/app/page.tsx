'use client';

import { useState, useMemo } from 'react';
import { Platform } from '@/types';
import { dummyChats } from '@/data/dummy';
import { ConnectionStatusBar } from '@/components/ConnectionStatusBar';
import { ChatList } from '@/components/ChatList';
import { PlatformTabs } from '@/components/PlatformTabs';

export default function Home() {
  const [selectedPlatform, setSelectedPlatform] = useState<Platform | null>(null);

  const filteredChats = useMemo(() => {
    if (!selectedPlatform) return dummyChats;
    return dummyChats.filter((chat) => chat.platform === selectedPlatform);
  }, [selectedPlatform]);

  const platformStatuses = useMemo(() => ({
    [Platform.SMS]: true,
    [Platform.WHATSAPP]: false,
    [Platform.TELEGRAM]: false,
    [Platform.SNAPCHAT]: false,
  }), []);

  return (
    <main className="flex flex-col h-screen max-w-md mx-auto border-x border-gray-200 bg-white">
      <header className="p-4 bg-white border-b border-gray-200">
        <h1 className="text-2xl font-bold text-gray-900">OmniChat</h1>
      </header>

      <ConnectionStatusBar statuses={platformStatuses} />

      <ChatList chats={filteredChats} />

      <PlatformTabs
        selectedPlatform={selectedPlatform}
        onSelect={setSelectedPlatform}
      />
    </main>
  );
}
