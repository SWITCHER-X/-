import React from 'react';
import { Platform } from '../types';

interface ConnectionStatusBarProps {
  statuses: Record<Platform, boolean>;
}

export const ConnectionStatusBar: React.FC<ConnectionStatusBarProps> = ({ statuses }) => {
  return (
    <div className="bg-gray-100 p-2 flex justify-around items-center border-b border-gray-200">
      {Object.values(Platform).map((platform) => (
        <div key={platform} className="flex items-center space-x-1">
          <div
            className={`w-2 h-2 rounded-full ${
              statuses[platform as Platform] ? 'bg-green-500' : 'bg-red-500'
            }`}
          />
          <span className="text-xs font-medium text-gray-600">{platform.charAt(0)}</span>
        </div>
      ))}
    </div>
  );
};
