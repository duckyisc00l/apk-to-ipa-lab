import SwiftUI

// The app's look: dark, big rounded cards with a bold title and a quiet line under it, round status badges and
// wide pill buttons.

/// A rounded card with an optional title and subtitle.
struct Card<Content: View>: View {
    var title: String? = nil
    var subtitle: String? = nil
    @ViewBuilder var content: Content

    var body: some View {
        VStack(alignment: .leading, spacing: 18) {
            if title != nil || subtitle != nil {
                VStack(alignment: .leading, spacing: 4) {
                    if let title { Text(title).font(.title3.bold()) }
                    if let subtitle { Text(subtitle).font(.subheadline).foregroundStyle(.secondary) }
                }
            }
            content
        }
        .padding(22)
        .frame(maxWidth: .infinity, alignment: .leading)
        .background(RoundedRectangle(cornerRadius: 30, style: .continuous).fill(Look.card))
        .overlay(RoundedRectangle(cornerRadius: 30, style: .continuous).strokeBorder(Color.white.opacity(0.07), lineWidth: 1))
    }
}

enum Look {
    static let card = Color(white: 0.11)
    static let field = Color(white: 0.17)
    static let blue = [Color(red: 0.16, green: 0.45, blue: 0.98), Color(red: 0.31, green: 0.58, blue: 1.0)]
    static let green = [Color(red: 0.15, green: 0.68, blue: 0.38), Color(red: 0.2, green: 0.8, blue: 0.45)]
    static let red = [Color(red: 0.83, green: 0.21, blue: 0.24), Color(red: 0.98, green: 0.26, blue: 0.27)]
    static let grey = [Color(white: 0.22), Color(white: 0.26)]
    static let purple = [Color(red: 0.5, green: 0.3, blue: 0.95), Color(red: 0.65, green: 0.4, blue: 1.0)]
}

/// A thin line between parts of a card.
struct CardLine: View {
    var body: some View { Rectangle().fill(Color.white.opacity(0.09)).frame(height: 1) }
}

/// Wide pill button with a soft gradient.
struct PillButtonStyle: ButtonStyle {
    var colors: [Color] = Look.blue
    var small = false

    func makeBody(configuration: Configuration) -> some View {
        Pill(configuration: configuration, colors: colors, small: small)
    }

    private struct Pill: View {
        let configuration: ButtonStyleConfiguration
        let colors: [Color]
        let small: Bool
        @Environment(\.isEnabled) private var enabled

        var body: some View {
            configuration.label
                .font(small ? .headline : .title3.bold())
                .foregroundStyle(.white)
                .frame(maxWidth: .infinity)
                .padding(.vertical, small ? 13 : 18)
                .background(Capsule().fill(LinearGradient(colors: colors, startPoint: .leading, endPoint: .trailing)))
                .shadow(color: (colors.last ?? .blue).opacity(enabled && !small ? 0.35 : 0), radius: 14, y: 6)
                .opacity(enabled ? (configuration.isPressed ? 0.85 : 1) : 0.35)
                .scaleEffect(configuration.isPressed ? 0.98 : 1)
                .animation(.easeOut(duration: 0.15), value: configuration.isPressed)
        }
    }
}

/// A round badge with a soft glow: the big status picture at the top of a card.
struct GlowBadge: View {
    let symbol: String
    let color: Color
    var size: CGFloat = 120

    var body: some View {
        ZStack {
            Circle().fill(color.opacity(0.14))
            Circle().strokeBorder(color.opacity(0.32), lineWidth: size * 0.07)
            Image(systemName: symbol)
                .font(.system(size: size * 0.32, weight: .semibold))
                .foregroundStyle(color)
        }
        .frame(width: size, height: size)
    }
}

/// A line of detail: coloured icon, small grey label, value under it.
struct InfoRow: View {
    let symbol: String
    let color: Color
    let label: String
    let value: String
    var mono = false

    var body: some View {
        HStack(alignment: .center, spacing: 16) {
            Image(systemName: symbol).font(.title3).foregroundStyle(color).frame(width: 30)
            VStack(alignment: .leading, spacing: 2) {
                Text(label).font(.subheadline).foregroundStyle(.secondary)
                Text(value).font(mono ? .body.monospaced() : .title3).lineLimit(2).minimumScaleFactor(0.7)
            }
            Spacer(minLength: 0)
        }
    }
}

/// A small note line with an info icon, as at the bottom of a status card.
struct NoteLine: View {
    let text: String
    var symbol = "info.circle"
    var body: some View {
        Label { Text(text) } icon: { Image(systemName: symbol) }
            .font(.subheadline).foregroundStyle(.secondary)
    }
}
