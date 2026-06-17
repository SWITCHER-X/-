import React from 'react';
import { Platform } from '../types';

interface PlatformTabsProps {
  selectedPlatform: Platform | null;
  onSelect: (platform: Platform | null) => void;
}

export const PlatformTabs: React.FC<PlatformTabsProps> = ({ selectedPlatform, onSelect }) => {
  return (
    <div className="flex border-t border-gray-200 bg-white">
      <button
        onClick={() => onSelect(null)}
        className={`flex-1 py-3 text-sm font-medium ${
          selectedPlatform === null ? 'text-blue-600 border-t-2 border-blue-600' : 'text-gray-500'
        }`}
      >
        All
      </button>
      {Object.values(Platform).map((platform) => (
        <button
          key={platform}
          onClick={() => onSelect(platform as Platform)}
          className={`flex-1 py-3 text-sm font-medium ${
            selectedPlatform === platform ? 'text-blue-600 border-t-2 border-blue-600' : 'text-gray-500'
          }`}
        >
          {platform.charAt(0) + platform.slice(1).toLowerCase()}
        </button>
      ))}
    </div>
  );
};
