
### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:*</string><string>applinks:www.eventbrite.com</string><string>applinks:mbk.thy.com</string><string>applinks:passbook.heathrow.com</string><string>applinks:checkin.si.amadeus.net</string><string>applinks:pass-cloud.appspot.com</string><string>applinks:mci.aircanada.com</string><string>applinks:services.aircanada.com</string><string>applinks:m.aircanada.ca</string><string>applinks:www.cathaypacific.com</string><string>applinks:mbp.swiss.com</string><string>applinks:prod.wap.ncrwebhost.mobi</string><string>applinks:www.usairwaysmobile.com</string><string>applinks:mobile.aegeanair.com</string><string>applinks:mobile.virginaustralia.com</string><string>applinks:check-in.virginaustralia.com</string></array>
</dict></plist>
```
