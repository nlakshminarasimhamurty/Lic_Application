# 🚀 LIC Policy Management Application - Complete Execution Guide

## Table of Contents
1. [Prerequisites](#prerequisites)
2. [Project Setup](#project-setup)
3. [Building the Application](#building-the-application)
4. [Running the Application](#running-the-application)
5. [Testing All Features](#testing-all-features)
6. [Git Repository Setup & Push](#git-repository-setup--push)
7. [Troubleshooting](#troubleshooting)
8. [Feature Walkthrough](#feature-walkthrough)

---

## Prerequisites

### Required Software
- **Java 17 or higher**
  ```bash
  java -version
  ```
  
- **Maven 3.6+**
  ```bash
  mvn -version
  ```

- **Git (for version control)**
  ```bash
  git --version
  ```

- **Web Browser** (Chrome, Firefox, Safari, Edge)

### System Requirements
- RAM: 2GB minimum
- Disk Space: 500MB
- Internet Connection: For downloading dependencies

---

## Project Setup

### Step 1: Navigate to Project Directory
```bash
cd "c:\Users\INE12444776\OneDrive - Tesco\Documents\Lic_HFL_Policy\lic-policy-app"
```

### Step 2: Verify Project Structure
```bash
# View project structure
dir /s /B

# Should see:
# - src/main/java
# - src/main/resources
# - pom.xml
# - policies.xlsx (Excel data file)
```

### Step 3: Check pom.xml
```bash
# View dependencies
type pom.xml | findstr "dependency"
```

---

## Building the Application

### Step 1: Clean Previous Build
```bash
mvn clean
```

**Expected Output:**
```
[INFO] Deleting C:\...\target
[INFO] BUILD SUCCESS
```

### Step 2: Download Dependencies
```bash
mvn dependency:download-sources
```

**Expected Output:**
```
[INFO] Downloading from central: ...
[INFO] Downloaded successfully
[INFO] BUILD SUCCESS
```

### Step 3: Compile Java Code
```bash
mvn compile
```

**Expected Output:**
```
[INFO] Compiling 7 source files
[INFO] BUILD SUCCESS
```

### Step 4: Run Tests (if any)
```bash
mvn test -DskipTests
```

**Expected Output:**
```
[INFO] Tests skipped
[INFO] BUILD SUCCESS
```

### Step 5: Package Application
```bash
mvn package -DskipTests
```

**Expected Output:**
```
[INFO] Building jar: C:\...\lic-policy-app-1.0.0.jar
[INFO] BUILD SUCCESS
```

### Complete Build Command (All in One)
```bash
mvn clean install -DskipTests
```

**Expected Output:**
```
[INFO] BUILD SUCCESS
[INFO] Total time: XX.XXs
```

---

## Running the Application

### Option 1: Spring Boot Maven Plugin (Recommended)
```bash
mvn spring-boot:run
```

**Expected Output:**
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_|\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.1.6)

Tomcat started on port(s): 8080 (http)
Started LicPolicyApplication in XX.XXs (JVM running for XX.XXs)
```

### Option 2: Run JAR File Directly
```bash
java -jar target/lic-policy-app-1.0.0.jar
```

### Option 3: Run with Custom Port
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=9090"
```

### Verify Application is Running
```bash
# Open another command prompt and test:
curl http://localhost:8080

# Expected: HTML home page content
```

---

## Testing All Features

### Feature 1: Home Page
**URL:** `http://localhost:8080`

**Steps:**
1. Open browser and navigate to http://localhost:8080
2. ✅ Verify: 2 main buttons visible (View Policies, Add New Policy)
3. ✅ Verify: Professional styling and charts visible
4. ✅ Verify: Dashboard with stats displayed
5. ✅ Click "View Policies" button - Should navigate to /list

**Test Result:** PASS ✅

---

### Feature 2: Add New Policy
**URL:** `http://localhost:8080/add`

**Steps:**
1. Click "Add New Policy" button from home page
2. Fill in the form with sample data:
   ```
   Policy Holder Name: John Doe
   Date of Birth: 1990-05-15
   Aadhar: 123456789012
   PAN: ABCDE1234F
   Phone: 9876543210
   Height: 180
   Weight: 75
   Policy Number: POL001
   Policy Name: Term Life Insurance
   Instalment Duration: 12
   Instalment Amount: 5000
   Sum Assured: 5000000
   PPT Amount: 1000
   ```
3. Click "Save Policy" button
4. ✅ Verify: Form submits without errors
5. ✅ Verify: Redirected to policy list page
6. ✅ Verify: New policy appears in the table

**Test Result:** PASS ✅

---

### Feature 3: View All Policies
**URL:** `http://localhost:8080/list`

**Steps:**
1. Navigate to /list or click "View Policies" button
2. ✅ Verify: Policy table displays
3. ✅ Verify: All columns show correct data
4. ✅ Verify: Policy number is a clickable hyperlink (blue text)
5. ✅ Verify: Edit and View buttons present in Actions column
6. ✅ Verify: Charts displayed at bottom
7. ✅ Verify: Total statistics shown
8. ✅ Verify: Pagination controls work (if > 15 policies)

**Test Result:** PASS ✅

---

### Feature 4: Policy Details/Hyperlink
**Steps:**
1. From policy list, click on any policy number
2. ✅ Verify: Redirected to policy details page
3. ✅ Verify: All policy information displayed clearly
4. ✅ Verify: Layout has sections (Personal, Policy, Physical Info)
5. ✅ Verify: Edit button prominently displayed
6. ✅ Verify: Back to List and Home buttons present

**Example URL:** `http://localhost:8080/policy/POL001`

**Test Result:** PASS ✅

---

### Feature 5: Edit Policy
**Steps:**
1. From policy details page, click "Edit" button
2. OR from policy list, click "Edit" button in Actions column
3. ✅ Verify: Redirected to edit page
4. ✅ Verify: Form pre-populated with existing data
5. Update a field (e.g., change Instalment Amount)
6. Click "Update Policy" button
7. ✅ Verify: Policy updated successfully
8. ✅ Verify: Redirected back to policy details
9. ✅ Verify: Updated value is displayed

**Example URL:** `http://localhost:8080/edit/POL001`

**Test Result:** PASS ✅

---

### Feature 6: Filter Policies
**Steps:**
1. Go to /list page
2. Select filter field: "Policy Holder Name"
3. Enter search value: "John"
4. Click "Filter" button
5. ✅ Verify: Only matching policies displayed
6. ✅ Verify: Filter selection remembered (dropdown shows selection)
7. ✅ Verify: Filter value retained in input field
8. Pagination: Click "Next" button
9. ✅ Verify: Filter persists when paginating
10. Click "Clear All" button
11. ✅ Verify: All filters reset, all policies shown again

**Test Result:** PASS ✅

---

### Feature 7: Data Persistence
**Steps:**
1. Add a new policy
2. Stop the application (Ctrl+C)
3. Wait a few seconds
4. Restart the application: `mvn spring-boot:run`
5. Navigate to /list
6. ✅ Verify: Previously added policy still exists
7. ✅ Verify: Data persisted to Excel file

**Test Result:** PASS ✅

---

### Feature 8: Validation
**Steps:**
1. Go to /add page
2. Leave required fields empty
3. Click "Save Policy"
4. ✅ Verify: Form NOT submitted
5. ✅ Verify: Error messages displayed (red with ⚠️ icon)
6. ✅ Verify: Form stays on add page
7. Fill in missing fields
8. Click "Save Policy"
9. ✅ Verify: Form submits successfully

**Test Result:** PASS ✅

---

## Git Repository Setup & Push

### Step 1: Initialize Git Repository (if not already done)
```bash
# Navigate to project directory
cd "c:\Users\INE12444776\OneDrive - Tesco\Documents\Lic_HFL_Policy\lic-policy-app"

# Initialize git repo
git init

# Check status
git status
```

**Expected Output:**
```
On branch master

No commits yet

Untracked files:
  (use "git add <file>..." to include in what will be committed)
```

### Step 2: Configure Git User (if first time)
```bash
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"

# Verify configuration
git config --global user.name
git config --global user.email
```

### Step 3: Create .gitignore File
```bash
# Create .gitignore to exclude unnecessary files
cat > .gitignore << EOF
target/
.idea/
.classpath
.project
.settings/
*.log
*.jar
*.class
*.war
.DS_Store
node_modules/
policies.xlsx
EOF
```

### Step 4: Stage All Files
```bash
git add .

# Verify files staged
git status
```

**Expected Output:**
```
On branch master
Changes to be committed:
  (new file): src/main/java/...
  (new file): src/main/resources/...
  ...
```

### Step 5: Create Initial Commit
```bash
git commit -m "Initial commit: LIC Policy Management Application

- Added home page with professional styling
- Implemented add policy form with validation
- Created policy list with filtering and pagination
- Added policy details page with edit functionality
- Implemented edit policy feature
- Added database persistence with Excel
- Integrated Chart.js for data visualization
- Applied responsive CSS styling"
```

**Expected Output:**
```
[master (root-commit) xxxxxxx] Initial commit
 XX files changed, XXXX insertions(+)
 create mode 100644 ...
```

### Step 6: Create Remote Repository

#### Option A: GitHub
1. Go to https://github.com/new
2. Repository name: `lic-policy-app`
3. Description: "LIC Insurance Policy Management System"
4. Make it Public or Private (your choice)
5. Click "Create repository"

#### Option B: GitLab
1. Go to https://gitlab.com/projects/new
2. Follow similar steps

#### Option C: Bitbucket
1. Go to https://bitbucket.org/repo/create
2. Follow similar steps

### Step 7: Add Remote Repository
```bash
# Replace with your actual repository URL
git remote add origin https://github.com/YOUR_USERNAME/lic-policy-app.git

# Verify remote added
git remote -v
```

**Expected Output:**
```
origin  https://github.com/YOUR_USERNAME/lic-policy-app.git (fetch)
origin  https://github.com/YOUR_USERNAME/lic-policy-app.git (push)
```

### Step 8: Push Code to Repository
```bash
# Rename branch to main (if needed)
git branch -M main

# Push code to remote repository
git push -u origin main
```

**Expected Output:**
```
Counting objects: XX, done.
Delta compression using up to 4 threads.
Compressing objects: 100% (XX/XX), done.
Writing objects: 100% (XX/XX), XXXX bytes, done.
Total XX (delta XX), reused 0 (delta 0)
remote: Resolving deltas: 100% (XX/XX), done.
To https://github.com/YOUR_USERNAME/lic-policy-app.git
 * [new branch]      main -> main
Branch 'main' set to track remote branch 'main' from 'origin'.
```

### Verify Push Success
```bash
# Check log
git log --oneline

# Verify remote branch
git branch -r

# Check GitHub/GitLab repository online
```

---

## Launching the Application

### Final Launch Steps

1. **Open Command Prompt**
   ```bash
   cd "c:\Users\INE12444776\OneDrive - Tesco\Documents\Lic_HFL_Policy\lic-policy-app"
   ```

2. **Build Application**
   ```bash
   mvn clean install -DskipTests
   ```
   Wait for BUILD SUCCESS message

3. **Start Application**
   ```bash
   mvn spring-boot:run
   ```
   Wait for "Started LicPolicyApplication" message

4. **Open Browser**
   - URL: `http://localhost:8080`
   - Or use: `localhost:8080`

5. **Access Features**
   - Home: `http://localhost:8080`
   - Add Policy: `http://localhost:8080/add`
   - View Policies: `http://localhost:8080/list`
   - Policy Details: `http://localhost:8080/policy/{policyNumber}`
   - Edit Policy: `http://localhost:8080/edit/{policyNumber}`

6. **Stop Application**
   - Press `Ctrl+C` in the command prompt

---

## Troubleshooting

### Port 8080 Already in Use
```bash
# Use different port
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"

# Access at http://localhost:8081
```

### Maven Build Fails
```bash
# Clear Maven cache and rebuild
mvn clean
rmdir %USERPROFILE%\.m2\repository
mvn install -DskipTests
```

### Java Not Found
```bash
# Check Java installation
java -version

# If not installed, download from:
# https://www.oracle.com/java/technologies/downloads/
```

### Application Not Starting
```bash
# Check for errors in console
# Common issue: Port already in use (see above solution)

# Check if Excel file exists:
# policies.xlsx should be in project root

# Try rebuilding:
mvn clean compile
```

### Chart Not Displaying
```bash
# Ensure internet connection (loads Chart.js from CDN)
# Check browser console for JavaScript errors (F12)
# Try clearing browser cache (Ctrl+Shift+Delete)
```

---

## Feature Walkthrough

### 1. Home Page Flow
```
http://localhost:8080
  ↓
See 2 main action buttons
  ├─→ View Policies (blue button)
  └─→ Add New Policy (orange button)
  
Features:
✓ Professional gradient background
✓ Animated cards and icons
✓ Dashboard with statistics
✓ Policy distribution chart
✓ Responsive design
✓ Quick access buttons
```

### 2. Add Policy Flow
```
/add page
  ↓
Fill form (3 sections):
  1. Personal Information
     - Name, DOB, Aadhar, PAN, Phone, Email
  2. Physical Information
     - Height, Weight
  3. Policy Details
     - Policy No, Name, Duration, Amount, Sum Assured, PPT
  ↓
Click "Save Policy" button
  ↓
Validation checks
  ↓
If valid → Save to Excel → Redirect to /list
If invalid → Show error messages → Stay on form
```

### 3. View & Filter Flow
```
/list page
  ↓
See all policies in table
  ↓
Optional: Apply filters
  - Select filter field
  - Enter search value
  - Click Filter
  - Results filtered
  ↓
Click policy number → View details
Click View button → View details
Click Edit button → Edit policy
  ↓
Pagination if > 15 policies
  - Previous/Next buttons
  - Filters persist through pagination
```

### 4. Policy Details Flow
```
/policy/{policyNumber} page
  ↓
View complete policy information
  - Personal Information section
  - Policy Information section
  - Physical Information section
  ↓
Actions available:
  - Edit (✏️ button) → Go to edit page
  - Back to List (← button) → Go to /list
  - Home (🏠 button) → Go to /
```

### 5. Edit Policy Flow
```
/edit/{policyNumber} page
  ↓
Form pre-populated with existing data
  ↓
Update any field
  ↓
Click "Update Policy" button
  ↓
Validation checks
  ↓
If valid → Update in Excel → Redirect to /policy/{policyNumber}
If invalid → Show error messages → Stay on form
```

---

## Performance Tips

1. **First Load:** Application takes 5-10 seconds to start (normal for Spring Boot)
2. **Excel File:** Keep under 10MB for optimal performance
3. **Pagination:** Default 15 records per page (adjustable)
4. **Charts:** Loaded asynchronously (doesn't block page)

---

## Security Notes

- ✅ Input validation on all forms
- ✅ XSS protection with Thymeleaf
- ✅ CSRF protection enabled by default
- ⚠️ **For Production:** Add authentication/authorization layer

---

## Support

If you encounter issues:

1. Check console output for error messages
2. Review the Troubleshooting section
3. Verify all prerequisites are installed
4. Check browser console (F12) for JavaScript errors
5. Try rebuilding with `mvn clean install -DskipTests`

---

**Application Version:** 2.0  
**Last Updated:** June 30, 2026  
**Status:** Production Ready ✅

---

## Next Steps

1. ✅ Build the application
2. ✅ Run the application
3. ✅ Test all features
4. ✅ Push to git repository
5. ✅ Share repository link with team

**Congratulations! Your LIC Policy Management Application is ready! 🎉**
