# ZIP Attachment Check

A simple Spring Boot web application that checks whether a file can be safely sent as an email attachment.

**Author:** Subhrajit Dey (77751), Vistula University

## Technologies
- Java
- Spring Boot (Spring Web)
- Thymeleaf
- Maven, IntelliJ IDEA

## Project structure
- `zip-attachment-check/src/main/java/.../controller/AttachmentController.java` – a single `@Controller` that handles `GET /` and `POST /`
- `zip-attachment-check/src/main/resources/templates/index.html` – the only Thymeleaf template (form + result)

## How to run
1. Open the project in IntelliJ IDEA.
2. Run `ZipAttachmentCheckApplication`.
3. Open `http://localhost:8080` in a browser.

## How it works
1. `GET /` – shows the empty form (`index.html`).
2. The user enters a **file name** and its **size in MB** and clicks **Check**.
3. `POST /` – the controller reads both values with `@RequestParam` and checks them in this order:
   - size **larger than 25 MB** → too large (red)
   - file name **contains `.exe`** (case-insensitive) → may contain a program (red)
   - otherwise → safe to send (green)
4. The message and a `safe` flag are added to the `Model`, and the same `index.html` page is returned.
5. Thymeleaf shows the result below the form: green when `safe` is `true`, red when it is `false`. The entered values stay in the form.

## Use cases

### 1. Safe file
File name: `photos.zip`, size: `5` MB → **"It is safe to send."** (green)

![Safe to send](zip-attachment-check/screenshots/safe.png)

### 2. File too large
File name: `photos.zip`, size: `30` MB → **"The file is too large to be sent via email. Please upload it to the cloud and share the link."** (red)

![Too large](zip-attachment-check/screenshots/too-large.png)

### 3. File contains ".exe"
File name: `photos.exe.zip`, size: `5` MB → **"It may contain a program. The recipient might rightly become suspicious."** (red)

![EXE warning](zip-attachment-check/screenshots/exe-warning.png)

## Notes
- The size check is done first, so a file that is both too large and contains `.exe` gets the "too large" message.
- Exactly 25 MB is allowed, because the rule is "larger than 25 MB".
