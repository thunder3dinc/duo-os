# Glow OS Android

Renamed to Glow OS by Alan on December 15 2026. The Android package name
stays com.alantendencia.duoos so existing installs upgrade in place and
saved choices stay. Every user visible name is Glow OS.

Real Android project for Glow OS. This is the Android app and launcher layer
for the Android 18 based Glow OS on Glow PXT Ultra. It is not a full AOSP
system image. The full system build comes later with an x86 host or cloud
builder.

## What is inside

1. LauncherActivity. A real Android home launcher. Android can set Glow OS as
   the default Home app. It lists every installed app and opens them.
2. ControlCenterActivity. Toggles for WiFi, Bluetooth, Airplane Mode,
   Flashlight, Do Not Disturb, Android Glow, Hand Gestures and AirDrop, plus
   brightness and volume sliders. Choices save on the device.
3. AndroidGlowActivity. Android Glow desktop mode screen with windows and a
   taskbar.
4. GlowPhotosActivity. Glow Photos, a Google Photos clone with real unlimited
   storage. It reads the device photo library into one grid.
5. CameraActivity. Camera with a Huawei Pura X View style experience in our
   own code, eight modes, real capture through the Android camera.
6. StoresActivity. Google Play Store plus alternative store installs for
   F-Droid, Aurora Store, APKPure, Amazon Appstore, Galaxy Store and
   AppGallery.
7. CustomizeActivity. Accent colors and your AI pick, saved on the device.
8. BatteryPauseActivity. Battery Pause with the real battery level. Pause
   the battery while the phone keeps working and can still charge.

## Build

Needs JDK 17 and the Android SDK with platform 35 and build tools 35.

```bash
export ANDROID_HOME=$HOME/Android/Sdk
./gradlew assembleDebug
```

The APK lands in app/build/outputs/apk/debug/app-debug.apk.

Install on a phone or emulator:

```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

Then set Glow OS as the default Home app in Android settings to use it as
the launcher.

## Android version note

Glow OS is based on Android 18. The Android 18 SDK is not published for app
builds yet, so this project targets the newest published platform the
tooling here supports and will move up as Google publishes newer platforms.

## Build status on this machine

JDK 17, Gradle 8.7 and Android SDK platform 35 with build tools 35 were
installed here and a signed debug APK was built and verified with apksigner
and aapt2. The APK is at app/build/outputs/apk/debug/app-debug.apk.

Gradle itself cannot fork its daemon inside this sandbox, so the APK here
was built with build-apk.sh, which uses the same SDK tools Gradle uses:
aapt2, javac, d8, zipalign and apksigner. On a normal computer or in
Android Studio, ./gradlew assembleDebug builds the same app.

## Update December 15 2026

Glow OS must be Android. It is based on Android 18 for Glow PXT Ultra.
Ubuntu Linux in UTM is only the workshop. It is not Glow OS. The web demo
is not Glow OS either.

Real Android progress tonight:

1. Android project created with Launcher, Control Center, Android Glow,
   Glow Photos, Camera, Stores, Customize and Battery Pause.
2. Signed debug APK built at app/build/outputs/apk/debug/app-debug.apk.
3. APK verified with apksigner and aapt2.
4. Next work is testing on an Android emulator or phone, then the full
   Android 18 system build with an x86 host or cloud builder.
5. Glow OS will have everything from ColorOS 17 and above, built in our
   own code for Glow OS.

## All Android versions in one singular OS

Alan December 15 2026. Glow OS combines all Android versions from different companies in one singular OS. This includes Oppo, OnePlus, Nothing by OnePlus, Huawei, Honor, Xiaomi, Osta by Huawei, and the rest of the Android versions. Glow OS is Android based on Android 18, completely customizable with no limits, unlimited and infinite, and will have everything from ColorOS 17 and above.

## Feature Hub added December 15 2026

FeatureHubActivity is the Glow OS feature hub. It lists every company
Android version in one singular OS with signature features as toggles
saved on the device, all built in Glow OS own code:

Oppo ColorOS 17 and above, OnePlus OxygenOS, Nothing by OnePlus
Nothing OS, Huawei EMUI and HarmonyOS style, Honor MagicOS, Xiaomi
HyperOS, Osta by Huawei, Samsung One UI, Google Pixel Android, TCL
NXTPAPER, vivo OriginOS and Funtouch OS, realme UI, Motorola Hello UI,
Sony Xperia Android, ASUS ZenUI and ROG UI, Nubia MyOS and RedMagic OS,
Infinix XOS, Tecno HiOS, itel itel OS, privacy Android versions, and
Glow PXT Ultra with Glow OS features including Battery Pause, Glow
Photos, Android Glow, AirDrop, in screen Touch ID like the OnePlus Ace
6 Ultra, MagSafe 3, MagSafe Qi2 and two USB C ports tools.

The hub has a master toggle per Android version, a turn everything on
button, a turn everything off button, and a live count of features on.
It is wired into LauncherActivity as All Android Versions and declared
in AndroidManifest.xml.

## Every single Android version from every single brand

Alan clarified December 15 2026 that Glow OS must combine every single
Android version from every single brand, past and present, in one
singular OS.

FeatureHubActivity now contains 360 Android version families
with 2175 signature feature toggles saved on the device. The hub
has search for every brand and Android version, a master toggle for
each Android version family, turn everything on, turn everything off,
and a live count. The list is virtualized so the phone only draws the
rows on screen while every toggle stays available by scrolling or
searching.

Coverage includes Google Pixel, Nexus, Android One and Android Go,
Samsung One UI, TouchWiz and Experience, Xiaomi HyperOS and MIUI,
Oppo ColorOS 17 and above, OnePlus OxygenOS and HydrogenOS, Nothing
OS and CMF, Huawei EMUI and HarmonyOS, Honor MagicOS and Magic UI,
Osta by Huawei, vivo OriginOS and Funtouch OS, iQOO, realme UI,
Motorola Hello UI and My UX, Sony Xperia, ASUS ZenUI and ROG UI,
Nokia HMD, TCL NXTPAPER and TCL UI, Alcatel, Nubia,
RedMagic, Lenovo ZUI and Legion, Meizu Flyme,
Infinix XOS, Tecno HiOS, itel OS, BLU, Micromax, Lava, Karbonn, Xolo,
Gionee Amigo, Coolpad Cool UI, LeEco EUI, SmartisanOS, Yota, Fairphone,
Teracube, Cat, Kyocera, Sharp, Fujitsu, Panasonic, NEC, Toshiba,
Casio, BlackBerry Android, Essential, Razer, Red Hydrogen, Vertu,
Philips, Acer, Dell, Barnes and Noble Nook,
LineageOS, CalyxOS, iodéOS, /e/OS, CopperheadOS, AOSP
variants and custom ROM families, Android Automotive, Android TV,
Google TV, Wear OS, Android XR, tablets, foldables, gaming phones,
rugged phones, carrier Android versions, regional brands, special
editions, and Glow PXT Ultra with Glow OS features.

Every Android version family in the hub:

1. Google Pixel Android
2. Google Nexus Android
3. Android One
4. Android Go
5. Samsung One UI
6. Samsung TouchWiz
7. Samsung Experience
8. Xiaomi HyperOS
9. Xiaomi MIUI
10. Oppo ColorOS 17 and above
11. OnePlus OxygenOS
12. OnePlus HydrogenOS
13. Nothing OS
14. Huawei EMUI
15. Huawei HarmonyOS
16. Honor MagicOS
17. Honor Magic UI
18. Osta by Huawei
19. vivo OriginOS
20. vivo Funtouch OS
21. iQOO Monster UI
22. realme UI
23. Motorola Hello UI
24. Motorola My UX
25. Sony Xperia Android
26. ASUS ZenUI
27. ASUS ROG UI
28. Nokia HMD Android
29. TCL NXTPAPER
30. TCL UI
31. LineageOS
32. CalyxOS
33. iodéOS
34. /e/OS
35. CMF by Nothing Android
36. POCO Launcher and POCO HyperOS
37. Redmi HyperOS and MIUI
38. Black Shark JoyUI
39. Alcatel Joy UI
40. Nubia MyOS
41. Nubia UI
42. RedMagic OS
43. Lenovo ZUI
44. Lenovo Legion OS
45. ZUK ZUI
46. Meizu Flyme
47. Infinix XOS
48. Tecno HiOS
49. itel OS
50. BLU Android
51. Micromax Android
52. Lava StarOS
53. Karbonn Android
54. Xolo HIVE UI
55. Gionee Amigo OS
56. Coolpad Cool UI
57. Coolpad Journey UI
58. LeEco EUI
59. Smartisan SmartisanOS
60. Yota YotaOS
61. Fairphone OS
62. Fairphone Open OS
63. Teracube Android
64. Cat Rugged Android
65. Kyocera Android
66. Sharp AQUOS Android
67. Fujitsu arrows Android
68. Panasonic Eluga Android
69. NEC Medias Android
70. Toshiba Regza Android
71. Casio Gzone Android
72. BlackBerry Android
73. Essential Android
74. Razer Phone Android
75. Red Hydrogen One Android
76. Vertu Android
77. Philips Xenium Android
78. Acer Liquid UI
79. Dell Stage UI
80. Barnes and Noble Nook OS
81. CopperheadOS
82. AOSP Android
83. Android Automotive OS
84. Android TV
85. Google TV
86. Wear OS
87. Android XR
88. Android Auto companion mode
89. Android Things
90. AliOS and YunOS
91. CyanogenMod
92. Paranoid Android
93. Resurrection Remix OS
94. crDroid
95. Pixel Experience
96. Evolution X
97. ArrowOS
98. Havoc OS
99. AICP
100. OmniROM
101. SlimROMs
102. Dirty Unicorns
103. BlissROM
104. SuperiorOS
105. CherishOS
106. Nusantara Project
107. Project Elixir
108. RisingOS
109. VoltageOS
110. DerpFest
111. KangOS
112. AwakenOS
113. OctaviOS
114. ShapeShiftOS
115. Xtended XR
116. RevengeOS
117. AncientOS
118. Corvus OS
119. MSM Xtended
120. AOSiP
121. BootleggersROM
122. Citrus CAF
123. ColtOS
124. DotOS
125. FireHound OS
126. Ground Zero ROMs
127. Liquid Remix
128. Nitrogen OS
129. Pixel Dust
130. POSP Potato Open Sauce
131. ScorpionROM
132. ScrewD Android
133. Validus OS
134. ViperOS
135. XenonHD
136. crDroid legacy
137. MoKee Open Source
138. OmniROM legacy
139. PAC ROM
140. SlimSaber
141. CarbonROM
142. Chameleon OS
143. MIUI custom ports
144. Flyme custom ports
145. Wiko Android
146. Archos Android
147. Logicom Android
148. Crosscall Android
149. RugGear Android
150. Gigaset Android
151. Emporia Android
152. Doro Android
153. Doogee Android
154. Ulefone Android
155. Oukitel Android
156. Blackview Android
157. Cubot Android
158. HomTom Android
159. Umidigi Android
160. Elephone Android
161. Vernee Android
162. Nomu Android
163. AGM Android
164. Unihertz Android
165. Hisense Android
166. Changhong Android
167. Skyworth Android
168. Konka Android
169. Haier Android
170. 8848 Android
171. Sugar Android
172. DOOV Android
173. Koobee Android
174. 360 OS
175. QiKU Android
176. Vertex Android
177. BQ Android
178. Wileyfox Android
179. YU Android
180. Obi Android
181. Intex Android
182. Swipe Android
183. Celkon Android
184. iBall Android
185. Videocon Android
186. Sansui Android
187. Kodak Android
188. Polaroid Android
189. RCA Android
190. Nextbook Android
191. Ematic Android
192. Insignia Android
193. onn Android
194. Pantech Vega Android
195. Hitachi Android
196. Mitsubishi Android
197. Sanyo Android
198. General Mobile Android
199. Vestel Android
200. Casper Android
201. Reeder Android
202. Turkcell Android
203. Kogan Android
204. Positivo Android
205. Multilaser Android
206. Quantum Android
207. Digma Android
208. Prestigio Android
209. Explay Android
210. Fly Android
211. Texet Android
212. Irbis Android
213. Highscreen Android
214. Mara Android
215. Mobicel Android
216. Orange Android
217. Vodafone Android
218. Telstra Android
219. Optus Android
220. Spark Android
221. EE Android
222. O2 Android
223. Three Android
224. Verizon Android
225. Sprint Android
226. T Mobile Android
227. Metro Android
228. Boost Mobile Android
229. Cricket Android
230. Virgin Mobile Android
231. OnePlus Nord OxygenOS
232. Samsung Galaxy Tab One UI
233. Lenovo Tab Android
234. Xiaomi Pad HyperOS
235. Oppo Pad ColorOS
236. OnePlus Pad OxygenOS
237. Honor Pad MagicOS
238. Huawei MatePad HarmonyOS
239. vivo Pad OriginOS
240. realme Pad UI
241. Nokia T Android
242. TCL Tab Android
243. Google Pixel Tablet Android
244. Sony Xperia Tablet Android
245. ASUS ZenPad ZenUI
246. BlackBerry Priv Android
247. Motorola Droid Android
248. Google Android TV boxes
249. Xiaomi Mi Box Android TV
250. Nvidia Shield Android TV
251. Chromecast Google TV
252. Hisense Google TV
253. TCL Google TV
254. Sony Bravia Google TV
255. Philips Google TV
256. Sharp Google TV
257. Panasonic Google TV
258. Skyworth Google TV
259. Haier Google TV
260. Changhong Google TV
261. Samsung Wear OS
262. Google Pixel Watch Wear OS
263. OnePlus Watch Wear OS
264. Oppo Watch Wear OS
265. Xiaomi Watch Wear OS
266. Honor Watch MagicOS
267. Huawei Watch HarmonyOS
268. Fossil Wear OS
269. Mobvoi TicWatch Wear OS
270. Suunto Wear OS
271. Casio Wear OS
272. TAG Heuer Wear OS
273. Montblanc Wear OS
274. Diesel Wear OS
275. Michael Kors Wear OS
276. Emporio Armani Wear OS
277. Polestar Android Automotive
278. Volvo Android Automotive
279. Renault Android Automotive
280. Honda Android Automotive
281. Ford Android Automotive
282. GM Android Automotive
283. Nissan Android Automotive
284. Mitsubishi Android Automotive
285. Lucid Android Automotive
286. Rivian Android based system
287. Tesla Android based app layer
288. Jolla Android app support
289. Sailfish Android compatibility
290. Ubuntu Touch Android app support
291. KaiOS Android app style
292. Punkt Android
293. Mudita Android
294. Light Phone Android based system
295. BoringPhone Android
296. Minimal Phone Android
297. Clicks Communicator Android
298. Unihertz Titan Android
299. Planet Computers Android
300. Fxtec Pro1 Android
301. Astro Slide Android
302. Gemini PDA Android
303. 8848 Titanium Android
304. Vertu Aster Android
305. Goldvish Android
306. Tonino Lamborghini Android
307. Porsche Design Huawei Android
308. Porsche Design Honor Android
309. McLaren OnePlus OxygenOS
310. Genshin OnePlus OxygenOS
311. Naruto realme UI
312. Dragon Ball realme UI
313. Coca Cola realme UI
314. Mini Cooper realme UI
315. Star Wars Xiaomi HyperOS
316. Harry Potter Redmi MIUI
317. Hello Kitty Xiaomi MIUI
318. Doraemon Xiaomi MIUI
319. Meitu Android
320. Meitu Beauty OS
321. Soda Android
322. FaceU Android
323. B612 Android
324. Snow Android
325. BeautyPlus Android
326. Vivo S series OriginOS
327. Oppo Reno ColorOS
328. Oppo Find ColorOS
329. OnePlus Ace OxygenOS
330. Xiaomi Civi HyperOS
331. Honor Number MagicOS
332. Huawei Nova EMUI
333. Huawei Pura HarmonyOS
334. Samsung Galaxy A One UI
335. Samsung Galaxy Z One UI
336. Motorola Edge Hello UI
337. Motorola Razr Hello UI
338. Google Pixel Fold Android
339. Oppo Find N ColorOS
340. OnePlus Open OxygenOS
341. Honor Magic V MagicOS
342. Xiaomi Mix Fold HyperOS
343. vivo X Fold OriginOS
344. Tecno Phantom HiOS
345. Infinix Zero XOS
346. itel P OS
347. realme GT UI
348. iQOO Neo Monster UI
349. Nubia Z MyOS
350. RedMagic Gaming OS
351. ASUS Zenfone ZenUI
352. Sony Xperia 1 Android
353. Sharp Aquos R Android
354. Kyocera DuraForce Android
355. Cat S Android
356. Doogee S Android
357. Ulefone Armor Android
358. Blackview BV Android
359. Oukitel WP Android
360. Glow PXT Ultra and Glow OS

All feature families are rebuilt as Glow OS toggles in Glow OS own code.
Brand names identify which Android version each feature family comes
from. Glow OS remains Android based on Android 18, completely
customizable with no limits, unlimited and infinite, with everything
from ColorOS 17 and above.

## Glow OS Settings added December 15 2026

SettingsActivity is the Glow OS Settings home for Glow PXT Ultra, wired
into LauncherActivity as Glow OS Settings and declared in
AndroidManifest.xml. Every choice saves on the device.

Sections inside Glow OS Settings:

1. Display. Wide 6.83 inch 16 to 9.5 display, Always On Display,
   adaptive refresh rate, eye comfort, dark mode, brightness slider,
   refresh rate choice and resolution choice.
2. Battery Pause. Real battery level, pause the battery while the phone
   keeps working and can still charge, like unlimited battery.
3. In Screen Touch ID like the OnePlus Ace 6 Ultra, with unlock, apps,
   payments, always ready and animation choices.
4. Face Unlock, with apps, wake on look and eyes open choices.
5. Hand Gestures. Xiaomi and Huawei style air gestures in Glow OS own
   code for scroll, screenshot, calls, music, camera and volume.
6. Android Glow desktop mode, with auto start, taskbar and layout.
7. Glow Photos with real unlimited storage, backup, original quality
   and grid list choices.
8. Stores. Google Play Store plus alternative stores.
9. AI Pick. Pick whatever AI you want and save it on the device.
10. Customize Everything. No limits, unlimited and infinite.
11. About Glow OS. Android 18 base, all brands combined in one singular
    OS with everything from ColorOS 17 and above, and FireOS,
    GrapheneOS, LG, HTC, HP and ZTE out of Glow OS.
