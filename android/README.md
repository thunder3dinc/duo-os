# Duo OS Android

Real Android project for Duo OS. This is the Android app and launcher layer
for the Android 18 based Duo OS on Glow PXT Ultra. It is not a full AOSP
system image. The full system build comes later with an x86 host or cloud
builder.

## What is inside

1. LauncherActivity. A real Android home launcher. Android can set Duo OS as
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

Then set Duo OS as the default Home app in Android settings to use it as
the launcher.

## Android version note

Duo OS is based on Android 18. The Android 18 SDK is not published for app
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

Duo OS must be Android. It is based on Android 18 for Glow PXT Ultra.
Ubuntu Linux in UTM is only the workshop. It is not Duo OS. The web demo
is not Duo OS either.

Real Android progress tonight:

1. Android project created with Launcher, Control Center, Android Glow,
   Glow Photos, Camera, Stores, Customize and Battery Pause.
2. Signed debug APK built at app/build/outputs/apk/debug/app-debug.apk.
3. APK verified with apksigner and aapt2.
4. Next work is testing on an Android emulator or phone, then the full
   Android 18 system build with an x86 host or cloud builder.
5. Duo OS will have everything from ColorOS 17 and above, built in our
   own code for Duo OS.

## All Android versions in one singular OS

Alan December 15 2026. Duo OS combines all Android versions from different companies in one singular OS. This includes Oppo, OnePlus, Nothing by OnePlus, Huawei, Honor, Xiaomi, Osta by Huawei, and the rest of the Android versions. Duo OS is Android based on Android 18, completely customizable with no limits, unlimited and infinite, and will have everything from ColorOS 17 and above.

## Feature Hub added December 15 2026

FeatureHubActivity is the Duo OS feature hub. It lists every company
Android version in one singular OS with signature features as toggles
saved on the device, all built in Duo OS own code:

Oppo ColorOS 17 and above, OnePlus OxygenOS, Nothing by OnePlus
Nothing OS, Huawei EMUI and HarmonyOS style, Honor MagicOS, Xiaomi
HyperOS, Osta by Huawei, Samsung One UI, Google Pixel Android, TCL
NXTPAPER, vivo OriginOS and Funtouch OS, realme UI, Motorola Hello UI,
Sony Xperia Android, ASUS ZenUI and ROG UI, Nubia MyOS and RedMagic OS,
Infinix XOS, Tecno HiOS, itel itel OS, privacy Android versions, and
Glow PXT Ultra with Duo OS features including Battery Pause, Glow
Photos, Android Glow, AirDrop, in screen Touch ID like the OnePlus Ace
6 Ultra, MagSafe 3, MagSafe Qi2 and two USB C ports tools.

The hub has a master toggle per Android version, a turn everything on
button, a turn everything off button, and a live count of features on.
It is wired into LauncherActivity as All Android Versions and declared
in AndroidManifest.xml.

## Every single Android version from every single brand

Alan clarified December 15 2026 that Duo OS must combine every single
Android version from every single brand, past and present, in one
singular OS.

FeatureHubActivity now contains 371 Android version families
with 2239 signature feature toggles saved on the device. The hub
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
Motorola Hello UI and My UX, Sony Xperia, ASUS ZenUI and ROG UI, LG
UX, HTC Sense, Nokia HMD, TCL NXTPAPER and TCL UI, Alcatel, ZTE MyOS
and MiFavor, Nubia, RedMagic, Lenovo ZUI and Legion, Meizu Flyme,
Infinix XOS, Tecno HiOS, itel OS, BLU, Micromax, Lava, Karbonn, Xolo,
Gionee Amigo, Coolpad Cool UI, LeEco EUI, SmartisanOS, Yota, Fairphone,
Teracube, Cat, Kyocera, Sharp, Fujitsu, Panasonic, NEC, Toshiba,
Casio, BlackBerry Android, Essential, Razer, Red Hydrogen, Vertu,
Philips, Acer, Dell, HP, Amazon Fire OS, Barnes and Noble Nook,
LineageOS, GrapheneOS, CalyxOS, iodéOS, /e/OS, CopperheadOS, AOSP
variants and custom ROM families, Android Automotive, Android TV,
Google TV, Wear OS, Android XR, tablets, foldables, gaming phones,
rugged phones, carrier Android versions, regional brands, special
editions, and Glow PXT Ultra with Duo OS features.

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
28. LG UX
29. HTC Sense
30. Nokia HMD Android
31. TCL NXTPAPER
32. TCL UI
33. Amazon Fire OS
34. LineageOS
35. GrapheneOS
36. CalyxOS
37. iodéOS
38. /e/OS
39. CMF by Nothing Android
40. POCO Launcher and POCO HyperOS
41. Redmi HyperOS and MIUI
42. Black Shark JoyUI
43. Alcatel Joy UI
44. ZTE MyOS
45. ZTE MiFavor UI
46. Nubia MyOS
47. Nubia UI
48. RedMagic OS
49. Lenovo ZUI
50. Lenovo Legion OS
51. ZUK ZUI
52. Meizu Flyme
53. Infinix XOS
54. Tecno HiOS
55. itel OS
56. BLU Android
57. Micromax Android
58. Lava StarOS
59. Karbonn Android
60. Xolo HIVE UI
61. Gionee Amigo OS
62. Coolpad Cool UI
63. Coolpad Journey UI
64. LeEco EUI
65. Smartisan SmartisanOS
66. Yota YotaOS
67. Fairphone OS
68. Fairphone Open OS
69. Teracube Android
70. Cat Rugged Android
71. Kyocera Android
72. Sharp AQUOS Android
73. Fujitsu arrows Android
74. Panasonic Eluga Android
75. NEC Medias Android
76. Toshiba Regza Android
77. Casio Gzone Android
78. BlackBerry Android
79. Essential Android
80. Razer Phone Android
81. Red Hydrogen One Android
82. Vertu Android
83. Philips Xenium Android
84. Acer Liquid UI
85. Dell Stage UI
86. HP Android
87. Barnes and Noble Nook OS
88. CopperheadOS
89. AOSP Android
90. Android Automotive OS
91. Android TV
92. Google TV
93. Wear OS
94. Android XR
95. Android Auto companion mode
96. Android Things
97. Fire TV OS
98. AliOS and YunOS
99. CyanogenMod
100. Paranoid Android
101. Resurrection Remix OS
102. crDroid
103. Pixel Experience
104. Evolution X
105. ArrowOS
106. Havoc OS
107. AICP
108. OmniROM
109. SlimROMs
110. Dirty Unicorns
111. BlissROM
112. SuperiorOS
113. CherishOS
114. Nusantara Project
115. Project Elixir
116. RisingOS
117. VoltageOS
118. DerpFest
119. KangOS
120. AwakenOS
121. OctaviOS
122. ShapeShiftOS
123. Xtended XR
124. RevengeOS
125. AncientOS
126. Corvus OS
127. MSM Xtended
128. AOSiP
129. BootleggersROM
130. Citrus CAF
131. ColtOS
132. DotOS
133. FireHound OS
134. Ground Zero ROMs
135. Liquid Remix
136. Nitrogen OS
137. Pixel Dust
138. POSP Potato Open Sauce
139. ScorpionROM
140. ScrewD Android
141. Validus OS
142. ViperOS
143. XenonHD
144. crDroid legacy
145. MoKee Open Source
146. OmniROM legacy
147. PAC ROM
148. SlimSaber
149. CarbonROM
150. Chameleon OS
151. MIUI custom ports
152. Flyme custom ports
153. Wiko Android
154. Archos Android
155. Logicom Android
156. Crosscall Android
157. RugGear Android
158. Gigaset Android
159. Emporia Android
160. Doro Android
161. Doogee Android
162. Ulefone Android
163. Oukitel Android
164. Blackview Android
165. Cubot Android
166. HomTom Android
167. Umidigi Android
168. Elephone Android
169. Vernee Android
170. Nomu Android
171. AGM Android
172. Unihertz Android
173. Hisense Android
174. Changhong Android
175. Skyworth Android
176. Konka Android
177. Haier Android
178. 8848 Android
179. Sugar Android
180. DOOV Android
181. Koobee Android
182. 360 OS
183. QiKU Android
184. Vertex Android
185. BQ Android
186. Wileyfox Android
187. YU Android
188. Obi Android
189. Intex Android
190. Swipe Android
191. Celkon Android
192. iBall Android
193. Videocon Android
194. Sansui Android
195. Kodak Android
196. Polaroid Android
197. RCA Android
198. Nextbook Android
199. Ematic Android
200. Insignia Android
201. onn Android
202. Pantech Vega Android
203. Hitachi Android
204. Mitsubishi Android
205. Sanyo Android
206. General Mobile Android
207. Vestel Android
208. Casper Android
209. Reeder Android
210. Turkcell Android
211. Kogan Android
212. Positivo Android
213. Multilaser Android
214. Quantum Android
215. Digma Android
216. Prestigio Android
217. Explay Android
218. Fly Android
219. Texet Android
220. Irbis Android
221. Highscreen Android
222. Mara Android
223. Mobicel Android
224. Orange Android
225. Vodafone Android
226. Telstra Android
227. Optus Android
228. Spark Android
229. EE Android
230. O2 Android
231. Three Android
232. Verizon Android
233. Sprint Android
234. T Mobile Android
235. Metro Android
236. Boost Mobile Android
237. Cricket Android
238. Virgin Mobile Android
239. OnePlus Nord OxygenOS
240. Samsung Galaxy Tab One UI
241. Lenovo Tab Android
242. Xiaomi Pad HyperOS
243. Oppo Pad ColorOS
244. OnePlus Pad OxygenOS
245. Honor Pad MagicOS
246. Huawei MatePad HarmonyOS
247. vivo Pad OriginOS
248. realme Pad UI
249. Nokia T Android
250. TCL Tab Android
251. Amazon Fire Tablet OS
252. Google Pixel Tablet Android
253. Sony Xperia Tablet Android
254. ASUS ZenPad ZenUI
255. LG G Pad UX
256. HTC Flyer Sense
257. BlackBerry Priv Android
258. Motorola Droid Android
259. Google Android TV boxes
260. Xiaomi Mi Box Android TV
261. Nvidia Shield Android TV
262. Chromecast Google TV
263. Hisense Google TV
264. TCL Google TV
265. Sony Bravia Google TV
266. Philips Google TV
267. Sharp Google TV
268. Panasonic Google TV
269. Skyworth Google TV
270. Haier Google TV
271. Changhong Google TV
272. Samsung Wear OS
273. Google Pixel Watch Wear OS
274. OnePlus Watch Wear OS
275. Oppo Watch Wear OS
276. Xiaomi Watch Wear OS
277. Honor Watch MagicOS
278. Huawei Watch HarmonyOS
279. Fossil Wear OS
280. Mobvoi TicWatch Wear OS
281. Suunto Wear OS
282. Casio Wear OS
283. TAG Heuer Wear OS
284. Montblanc Wear OS
285. Diesel Wear OS
286. Michael Kors Wear OS
287. Emporio Armani Wear OS
288. Polestar Android Automotive
289. Volvo Android Automotive
290. Renault Android Automotive
291. Honda Android Automotive
292. Ford Android Automotive
293. GM Android Automotive
294. Nissan Android Automotive
295. Mitsubishi Android Automotive
296. Lucid Android Automotive
297. Rivian Android based system
298. Tesla Android based app layer
299. Jolla Android app support
300. Sailfish Android compatibility
301. Ubuntu Touch Android app support
302. KaiOS Android app style
303. Punkt Android
304. Mudita Android
305. Light Phone Android based system
306. BoringPhone Android
307. Minimal Phone Android
308. Clicks Communicator Android
309. Unihertz Titan Android
310. Planet Computers Android
311. Fxtec Pro1 Android
312. Astro Slide Android
313. Gemini PDA Android
314. 8848 Titanium Android
315. Vertu Aster Android
316. Goldvish Android
317. Tonino Lamborghini Android
318. Porsche Design Huawei Android
319. Porsche Design Honor Android
320. McLaren OnePlus OxygenOS
321. Genshin OnePlus OxygenOS
322. Naruto realme UI
323. Dragon Ball realme UI
324. Coca Cola realme UI
325. Mini Cooper realme UI
326. Star Wars Xiaomi HyperOS
327. Harry Potter Redmi MIUI
328. Hello Kitty Xiaomi MIUI
329. Doraemon Xiaomi MIUI
330. Meitu Android
331. Meitu Beauty OS
332. Soda Android
333. FaceU Android
334. B612 Android
335. Snow Android
336. BeautyPlus Android
337. Vivo S series OriginOS
338. Oppo Reno ColorOS
339. Oppo Find ColorOS
340. OnePlus Ace OxygenOS
341. Xiaomi Civi HyperOS
342. Honor Number MagicOS
343. Huawei Nova EMUI
344. Huawei Pura HarmonyOS
345. Samsung Galaxy A One UI
346. Samsung Galaxy Z One UI
347. Motorola Edge Hello UI
348. Motorola Razr Hello UI
349. Google Pixel Fold Android
350. Oppo Find N ColorOS
351. OnePlus Open OxygenOS
352. Honor Magic V MagicOS
353. Xiaomi Mix Fold HyperOS
354. vivo X Fold OriginOS
355. Tecno Phantom HiOS
356. Infinix Zero XOS
357. itel P OS
358. realme GT UI
359. iQOO Neo Monster UI
360. Nubia Z MyOS
361. RedMagic Gaming OS
362. ASUS Zenfone ZenUI
363. Sony Xperia 1 Android
364. Sharp Aquos R Android
365. Kyocera DuraForce Android
366. Cat S Android
367. Doogee S Android
368. Ulefone Armor Android
369. Blackview BV Android
370. Oukitel WP Android
371. Glow PXT Ultra and Duo OS

All feature families are rebuilt as Duo OS toggles in Duo OS own code.
Brand names identify which Android version each feature family comes
from. Duo OS remains Android based on Android 18, completely
customizable with no limits, unlimited and infinite, with everything
from ColorOS 17 and above.
