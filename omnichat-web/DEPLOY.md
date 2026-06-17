# OmniChat Web Deployment Guide (Vercel)

This project is ready for deployment on [Vercel](https://vercel.com).

## Prerequisites

1. A Vercel account.
2. Vercel CLI installed (`npm i -g vercel`) or access to the Vercel Dashboard.

## Option 1: Deployment via Vercel Dashboard (Recommended)

1. **Upload your code** to a GitHub/GitLab/Bitbucket repository.
2. **Import the Project** on Vercel:
   - Click "Add New" > "Project".
   - Select your repository.
   - Set the **Root Directory** to `omnichat-web`.
3. **Configure Settings**:
   - Framework Preset: `Next.js`.
   - Build Command: `npm run build`.
   - Output Directory: `.next`.
4. **Environment Variables**:
   - Add variables from `.env.example`.
5. **Deploy**: Click "Deploy".

## Option 2: Deployment via Vercel CLI

1. Navigate to the web directory:
   ```bash
   cd omnichat-web
   ```
2. Login to Vercel:
   ```bash
   vercel login
   ```
3. Link and Deploy:
   ```bash
   vercel --prod
   ```

## Post-Deployment

Once deployed, the app will serve the unified chat dashboard with mock data. Real-time platform integration (Matrix/WhatsApp/Telegram) can be enabled by configuring the respective environment variables and implementing the backend bridges.
