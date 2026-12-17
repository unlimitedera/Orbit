// Orbit service worker. Copyright (c) 2026 Omar Gabr (UnlimitedEra). All rights reserved.
// Pass-through only: nothing is cached, so the panel always shows live router data.
self.addEventListener('install',()=>self.skipWaiting());
self.addEventListener('activate',e=>e.waitUntil(self.clients.claim()));
self.addEventListener('fetch',()=>{});
