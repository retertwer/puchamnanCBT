# រៀបចំអេបសម្រាប់អាប់ដេតចូល Play Store

ឯកសារនេះរៀបរាប់ពីជំហានចាំបាច់ដើម្បីរៀបចំកម្មវិធីរបស់អ្នកសម្រាប់ការអាប់ដេត (Update) ទៅកាន់ Google Play Store។

## ការផ្លាស់ប្តូរដែលបានស្នើឡើង

### កំណែទម្រង់ Build Configuration

យើងនឹងធ្វើការកែសម្រួលឯកសារ `app/build.gradle.kts` ដើម្បីតម្លើងលេខកូដជំនាន់ (Version) និងបង្កើនប្រសិទ្ធភាពកម្មវិធី។

#### [MODIFY] [build.gradle.kts](file:///C:/Users/C.N/AndroidStudioProjects/MyApplicationquiz2/app/build.gradle.kts)

1. **តម្លើង Version**:
   - `versionCode`: ពី `14` ទៅ `15` (Play Store ត្រូវការលេខខ្ពស់ជាងមុនជានិច្ច)។
   - `versionName`: ពី `"1.0"` ទៅ `"1.1"` (ឬតាមការចង់បានរបស់អ្នក)។
2. **បង្កើនប្រសិទ្ធភាព (Optimization)**:
   - បើក `isMinifyEnabled = true` និង `isShrinkResources = true` ក្នុង `release` build type ដើម្បីកាត់បន្ថយទំហំអេប និងការពារកូដ (Obfuscation)។

## ជំហានបន្ទាប់បន្ទាប់ពីកូដត្រូវបានកែប្រែ

បន្ទាប់ពីខ្ញុំកែប្រែកូដរួច អ្នកត្រូវធ្វើដូចខាងក្រោមតាមរយៈ Android Studio UI៖
1. **Generate Signed Bundle / APK**: ប្រើ `Build > Generate Signed Bundle / APK...` ដើម្បីបង្កើតឯកសារ `.aab` សម្រាប់បង្ហោះ។
2. **តេស្ត Release Build**: សាកល្បងដំឡើង release build លើទូរស័ព្ទពិត ដើម្បីប្រាកដថា R8/ProGuard មិនធ្វើឱ្យអេបគាំង (ព្រោះយើងបើក Minify)។

## ផែនការផ្ទៀងផ្ទាត់ (Verification Plan)

### ការផ្ទៀងផ្ទាត់ដោយស្វ័យប្រវត្តិ
- ដំណើរការ `gradlew assembleRelease` ដើម្បីប្រាកដថាអេបអាច Build បានជោគជ័យជាមួយការកំណត់ថ្មី។

### ការផ្ទៀងផ្ទាត់ដោយដៃ
- ពិនិត្យមើលឯកសារ `build.gradle.kts` ឡើងវិញដើម្បីប្រាកដថា `versionCode` ត្រូវបានប្តូរត្រឹមត្រូវ។
