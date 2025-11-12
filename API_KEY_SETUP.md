# API Key Security Setup

This project implements secure API key storage following Android development best practices.

## 🔐 Security Implementation

### Current Setup

The News API key is now stored securely using the following approach:

1. **local.properties**: API key stored in `local.properties` (automatically excluded from version
   control)
2. **BuildConfig**: Build script reads from `local.properties` and exposes as
   `BuildConfig.NEWS_API_KEY`
3. **Constants**: Centralized access through `Constants.NEWS_API_KEY` with validation

### Files Modified

- `local.properties` - Added `NEWS_API_KEY` configuration
- `app/build.gradle.kts` - Added BuildConfig field generation
- `util/Constants.kt` - Created centralized configuration
- `viewmodel/NewsViewModel.kt` - Updated to use secure API key

## 🚀 Setup Instructions

### For New Team Members

1. Create or update your `local.properties` file in the project root
2. Add your News API key:
   ```
   NEWS_API_KEY=your_actual_api_key_here
   ```
3. Build the project - the API key will be automatically injected

### Getting a News API Key

1. Visit [NewsAPI.org](https://newsapi.org/)
2. Sign up for a free account
3. Copy your API key from the dashboard
4. Add it to `local.properties` as shown above

## 🛡️ Security Benefits

### ✅ What We Achieved

- **No hardcoded secrets** in source code
- **Version control safe** - `local.properties` is gitignored
- **Build-time injection** - API key added during compilation
- **Type-safe access** - Compile-time validation
- **Error handling** - Clear error message if key is missing

### ❌ What We Avoided

- Hardcoded API keys in source files
- Accidental commits of sensitive data
- Runtime string manipulation of keys
- Unclear error messages

## 🔧 Advanced Configuration

### Environment-Specific Keys

You can configure different API keys for different build types:

```kotlin
// In app/build.gradle.kts
buildTypes {
    debug {
        buildConfigField("String", "NEWS_API_KEY", "\"${localProperties.getProperty("NEWS_API_KEY_DEBUG", "")}\"")
    }
    release {
        buildConfigField("String", "NEWS_API_KEY", "\"${localProperties.getProperty("NEWS_API_KEY_RELEASE", "")}\"")
    }
}
```

### CI/CD Integration

For continuous integration, set the API key as an environment variable:

```bash
# In your CI/CD pipeline
echo "NEWS_API_KEY=$NEWS_API_KEY" >> local.properties
```

## 📋 Verification

To verify the setup is working:

1. Build the project successfully
2. Check that `Constants.NEWS_API_KEY` returns your key
3. Verify API calls work in the app
4. Confirm `local.properties` is not tracked by git

## 🚨 Important Notes

- **Never commit** `local.properties` to version control
- **Each developer** needs their own API key in `local.properties`
- **Production builds** should use environment variables or secure build systems
- **Keep API keys private** and rotate them periodically

## 🏗️ Build Process

The build process automatically:

1. Reads `NEWS_API_KEY` from `local.properties`
2. Generates `BuildConfig.NEWS_API_KEY` at compile time
3. Makes the key available to `Constants.NEWS_API_KEY`
4. Validates the key exists before use

This ensures secure, maintainable, and version-control-safe API key management.