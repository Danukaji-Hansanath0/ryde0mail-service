# Mail Service - Class Diagram

```mermaid
classDiagram
    direction TB

    %% ============ Config Package ============
    class MailConfig {
        +javaMailSender() JavaMailSender
        +objectMapper() ObjectMapper
    }
    
    class SecurityConfig {
        +securityFilterChain(HttpSecurity) SecurityFilterChain
    }
    
    class SwaggerConfig {
        +openAPI() OpenAPI
    }

    %% ============ Controller Package ============
    class MailController {
        -mailService : MailService
        +sendMail(EmailRequest) ResponseEntity~EmailResult~
    }

    %% ============ DTO Package ============
    class EmailRequest {
        -messageId : String
        -from : String
        -to : List~String~
        -cc : List~String~
        -bcc : List~String~
        -subject : String
        -template : String
        -model : Map~String, Object~
        -html : boolean
        +getMessageId() String
        +getFrom() String
        +getTo() List~String~
        +getSubject() String
        +getTemplate() String
        +getModel() Map~String, Object~
        +isHtml() boolean
    }
    
    class EmailResult {
        -messageId : String
        -provider : String
        -status : Status
        -error : String
        +getMessageId() String
        +getProvider() String
        +getStatus() Status
        +getError() String
        +builder() Builder
    }
    
    class Status {
        <<enumeration>>
        SENT
        FAILED
        RETRYING
    }

    %% ============ Exception Package ============
    class ApiError {
        +timestamp : OffsetDateTime
        +status : int
        +error : String
        +message : String
        +path : String
        +traceId : String
        +details : List~String~
    }
    
    class GlobalExceptionHandler {
        -build(HttpStatus, String, String, List) ResponseEntity~ApiError~
        +handleNotFound(NotFoundException, HttpServletRequest) ResponseEntity~ApiError~
        +handleBadRequest(BadRequestException, HttpServletRequest) ResponseEntity~ApiError~
        +handleUnauthorized(UnauthorizedException, HttpServletRequest) ResponseEntity~ApiError~
        +handleForbidden(ForbiddenException, HttpServletRequest) ResponseEntity~ApiError~
        +handleConflict(ConflictException, HttpServletRequest) ResponseEntity~ApiError~
    }
    
    class BadRequestException {
        <<RuntimeException>>
    }
    
    class NotFoundException {
        <<RuntimeException>>
    }
    
    class UnauthorizedException {
        <<RuntimeException>>
    }
    
    class ForbiddenException {
        <<RuntimeException>>
    }
    
    class ConflictException {
        <<RuntimeException>>
    }

    %% ============ Model Package ============
    class Mail {
        -id : UUID
        -recipient : String
        -subject : MailSubject
        -body : String
        +equals(Object) boolean
        +hashCode() int
    }
    
    class MailSubject {
        -id : UUID
        -value : String
    }
    
    class Mailbox {
        -id : UUID
        -userId : UUID
        -type : MailboxType
        -quotaBytes : long
        +equals(Object) boolean
        +hashCode() int
    }
    
    class MailboxType {
        <<enumeration>>
        INBOX
        SENT
        ARCHIVE
    }
    
    class MailboxMessage {
        -id : UUID
        -mailboxId : UUID
        -mailId : UUID
        -receivedAt : Instant
        -read : boolean
    }
    
    class Message {
        -id : UUID
        -subject : String
        -bodyId : UUID
        -createdAt : Instant
    }
    
    class MessageBody {
        -id : UUID
        -content : String
        -isHtml : boolean
    }
    
    class Attachment {
        -id : UUID
        -messageId : UUID
        -filename : String
        -contentType : String
        -size : long
    }

    %% ============ Provider Package ============
    class EmailProvider {
        <<interface>>
        +getName() String
        +isHealthy() boolean
        +send(EmailMessage) EmailResult
    }
    
    class SmtpEmailProvider {
        -mailSender : JavaMailSender
        +getName() String
        +isHealthy() boolean
        +send(EmailMessage) EmailResult
        -sendHtmlEmail(EmailMessage) void
        -sendPlainTextEmail(EmailMessage) void
        -setCommonEmailFields(MailSetter, EmailMessage) void
        -buildEmailResult(Status, String) EmailResult
    }
    
    class EmailMessage {
        -from : String
        -to : List~String~
        -cc : List~String~
        -bcc : List~String~
        -subject : String
        -body : String
        -isHtml : boolean
        +getFrom() String
        +getTo() List~String~
        +getCc() List~String~
        +getBcc() List~String~
        +getSubject() String
        +getBody() String
        +isHtml() boolean
    }
    
    class MailSetter {
        <<interface>>
        +setFrom(String) void
        +setTo(List~String~) void
        +setCc(List~String~) void
        +setBcc(List~String~) void
        +setSubject(String) void
    }
    
    class SimpleMailSetter {
        -simple : SimpleMailMessage
        +setFrom(String) void
        +setTo(List~String~) void
        +setCc(List~String~) void
        +setBcc(List~String~) void
        +setSubject(String) void
    }
    
    class MimeMailSetter {
        -helper : MimeMessageHelper
        +setFrom(String) void
        +setTo(List~String~) void
        +setCc(List~String~) void
        +setBcc(List~String~) void
        +setSubject(String) void
    }
    
    class ProviderSelector {
        -providers : List~EmailProvider~
        +select() EmailProvider
    }

    %% ============ Repository Package ============
    class MailboxRepository {
        <<interface>>
        +findByUserId(UUID) List~Mailbox~
    }
    
    class MailboxMessageRepository {
        <<interface>>
        +findByMailboxId(UUID) List~MailboxMessage~
    }
    
    class MessageRepository {
        <<interface>>
        +findById(UUID) Optional~Message~
    }
    
    class MessageBodyRepository {
        <<interface>>
        +findById(UUID) Optional~MessageBody~
    }
    
    class AttachmentRepository {
        <<interface>>
        +findByMessageId(UUID) List~Attachment~
    }
    
    class UserRepository {
        <<interface>>
        +findByEmail(String) Optional~User~
    }

    %% ============ Service Package ============
    class MailService {
        <<interface>>
        +sendEmail(EmailRequest) EmailResult
    }
    
    class MailServiceImpl {
        -renderer : TemplateRenderer
        -providerSelector : ProviderSelector
        +sendEmail(EmailRequest) EmailResult
        -onRetryExhausted(EmailRequest, Throwable) EmailResult
        -onCircuitOpen(EmailRequest, Throwable) EmailResult
    }

    %% ============ Template Package ============
    class TemplateRenderer {
        <<interface>>
        +render(String, Map~String, Object~) String
    }
    
    class ThymeleafTemplateRenderer {
        -templateEngine : TemplateEngine
        +render(String, Map~String, Object~) String
    }

    %% ============ Relationships ============
    
    %% Controller relationships
    MailController --> MailService : uses
    MailController ..> EmailRequest : accepts
    MailController ..> EmailResult : returns
    
    %% Service relationships
    MailService <|.. MailServiceImpl : implements
    MailServiceImpl --> TemplateRenderer : uses
    MailServiceImpl --> ProviderSelector : uses
    MailServiceImpl ..> EmailRequest : consumes
    MailServiceImpl ..> EmailResult : produces
    
    %% Template relationships
    TemplateRenderer <|.. ThymeleafTemplateRenderer : implements
    
    %% Provider relationships
    EmailProvider <|.. SmtpEmailProvider : implements
    ProviderSelector o-- EmailProvider : contains
    SmtpEmailProvider ..> EmailMessage : uses
    SmtpEmailProvider ..> EmailResult : returns
    SmtpEmailProvider --> MailSetter : uses
    MailSetter <|.. SimpleMailSetter : implements
    MailSetter <|.. MimeMailSetter : implements
    
    %% DTO relationships
    EmailResult *-- Status : contains
    
    %% Model relationships
    Mail --> MailSubject : references
    Mailbox *-- MailboxType : contains
    Message --> MessageBody : references
    Attachment --> Message : belongs to
    MailboxMessage --> Mailbox : belongs to
    MailboxMessage --> Mail : references
    
    %% Repository relationships
    MailboxRepository ..> Mailbox : manages
    MailboxMessageRepository ..> MailboxMessage : manages
    MessageRepository ..> Message : manages
    MessageBodyRepository ..> MessageBody : manages
    AttachmentRepository ..> Attachment : manages
    
    %% Exception relationships
    GlobalExceptionHandler ..> ApiError : produces
    GlobalExceptionHandler ..> BadRequestException : handles
    GlobalExceptionHandler ..> NotFoundException : handles
    GlobalExceptionHandler ..> UnauthorizedException : handles
    GlobalExceptionHandler ..> ForbiddenException : handles
    GlobalExceptionHandler ..> ConflictException : handles
```

## Key Components

### Controller Layer
- **MailController**: REST API endpoint for sending emails

### Service Layer
- **MailService**: Interface defining email sending operations
- **MailServiceImpl**: Implementation with retry and circuit breaker patterns

### Provider Layer
- **EmailProvider**: Interface for email provider implementations
- **SmtpEmailProvider**: SMTP-based email provider
- **ProviderSelector**: Selects healthy email providers

### Template Layer
- **TemplateRenderer**: Interface for rendering email templates
- **ThymeleafTemplateRenderer**: Thymeleaf-based template renderer

### Model Layer
- **Mail**: Email entity
- **Mailbox**: User mailbox entity
- **Message**: Message metadata
- **MessageBody**: Message content
- **Attachment**: Email attachment

### Repository Layer
- JPA repositories for data persistence

### Exception Handling
- **GlobalExceptionHandler**: Centralized exception handling
- Custom exceptions for different error scenarios

