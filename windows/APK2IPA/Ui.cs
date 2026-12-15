using System.Drawing.Drawing2D;
using System.Runtime.InteropServices;
using Microsoft.Win32;

namespace Apk2Ipa;

/// <summary>Colours and fonts in the style of Windows 11, light or dark to match the PC (APK2IPA_THEME=light|dark
/// overrides it). The accent is the app icon's orange.</summary>
static class Theme
{
    public static readonly bool Dark = IsDark();
    public static readonly Color Bg = Dark ? C(0x111111) : C(0xF2F2F4);
    public static readonly Color Card = Dark ? C(0x1F1F21) : C(0xFFFFFF);
    public static readonly Color Border = Dark ? C(0x2E2E31) : C(0xE4E4E7);
    public static readonly Color Text = Dark ? C(0xF5F5F5) : C(0x18181B);
    public static readonly Color Sub = Dark ? C(0xA1A1AA) : C(0x6B6B73);
    public static readonly Color Field = Dark ? C(0x161618) : C(0xF8F8FA);
    public static readonly Color FieldBorder = Dark ? C(0x3A3A3E) : C(0xD4D4D8);
    public static readonly Color Track = Dark ? C(0x2C2C2F) : C(0xE9E9EC);
    public static readonly Color Accent = C(0xF26A1B);
    public static readonly Color Accent2 = C(0xFF8A3D);
    public static readonly Color AccentSoft = Dark ? C(0x3A2416) : C(0xFDEBDD);
    public static readonly Color Good = Dark ? C(0x34C759) : C(0x1E9E46);
    public static readonly Color GoodSoft = Dark ? C(0x173322) : C(0xDDF3E4);
    public static readonly Color Warn = Dark ? C(0xFFB340) : C(0xC77700);
    public static readonly Color WarnSoft = Dark ? C(0x3A2C12) : C(0xFDF0D8);
    public static readonly Color Bad = Dark ? C(0xFF453A) : C(0xD92D20);
    public static readonly Color Bad2 = Dark ? C(0xFF6B60) : C(0xF04438);
    public static readonly Color BadSoft = Dark ? C(0x3A1715) : C(0xFDE3E1);
    public static readonly Color Secondary = Dark ? C(0x2A2A2D) : C(0xF4F4F5);
    public static readonly Color SecondaryHover = Dark ? C(0x343438) : C(0xE9E9EC);

    public static readonly string Family = FontExists("Segoe UI Variable Text") ? "Segoe UI Variable Text" : "Segoe UI";
    public static readonly string Display = FontExists("Segoe UI Variable Display") ? "Segoe UI Variable Display" : "Segoe UI";
    public static readonly string Icons = FontExists("Segoe Fluent Icons") ? "Segoe Fluent Icons" : "Segoe MDL2 Assets";
    public static readonly Font Body = new(Family, 10f);
    public static readonly Font Small = new(Family, 9f);
    public static readonly Font Strong = new(Family, 10f, FontStyle.Bold);
    public static readonly Font Title = new(Display, 24f, FontStyle.Bold);
    public static readonly Font Heading = new(Display, 13.5f, FontStyle.Bold);
    public static readonly Font Big = new(Display, 18f, FontStyle.Bold);
    public static readonly Font Value = new(Display, 11.5f);
    public static readonly Font Mono = FontExists("Cascadia Mono") ? new Font("Cascadia Mono", 9f) : new Font("Consolas", 9f);
    public static Font Icon(float size) => new(Icons, size);

    static Color C(int rgb) => Color.FromArgb(255, (rgb >> 16) & 255, (rgb >> 8) & 255, rgb & 255);
    static bool FontExists(string n) { using var f = new Font(n, 10f); return f.Name == n; }
    static bool IsDark()
    {
        string o = Environment.GetEnvironmentVariable("APK2IPA_THEME");
        if (o == "dark") return true;
        if (o == "light") return false;
        try { return Registry.GetValue(@"HKEY_CURRENT_USER\Software\Microsoft\Windows\CurrentVersion\Themes\Personalize", "AppsUseLightTheme", 1) is int v && v == 0; }
        catch { return false; }
    }

    public static GraphicsPath Round(RectangleF r, float rad)
    {
        var p = new GraphicsPath(); rad = Math.Min(rad, Math.Min(r.Width, r.Height) / 2f); float d = rad * 2;
        if (rad <= 0.5f) { p.AddRectangle(r); return p; }
        p.AddArc(r.X, r.Y, d, d, 180, 90); p.AddArc(r.Right - d, r.Y, d, d, 270, 90);
        p.AddArc(r.Right - d, r.Bottom - d, d, d, 0, 90); p.AddArc(r.X, r.Bottom - d, d, d, 90, 90);
        p.CloseFigure(); return p;
    }

    [DllImport("dwmapi.dll")] static extern int DwmSetWindowAttribute(IntPtr h, int attr, ref int val, int size);
    [DllImport("uxtheme.dll", CharSet = CharSet.Unicode)] static extern int SetWindowTheme(IntPtr h, string app, string id);

    /// <summary>Title bar to match: dark on dark mode, and on Windows 11 the caption takes the window's own colour.</summary>
    public static void TitleBar(IntPtr h)
    {
        try
        {
            int dark = Dark ? 1 : 0; DwmSetWindowAttribute(h, 20, ref dark, 4);
            int cap = Bg.R | Bg.G << 8 | Bg.B << 16; DwmSetWindowAttribute(h, 35, ref cap, 4);
            int txt = Text.R | Text.G << 8 | Text.B << 16; DwmSetWindowAttribute(h, 36, ref txt, 4);
            int corner = 2; DwmSetWindowAttribute(h, 33, ref corner, 4);
        }
        catch { }
    }
    /// <summary>Dark scroll bars on a scrolling control in dark mode.</summary>
    public static void Scrollbars(Control c)
    {
        if (!Dark) return;
        void Set() { try { SetWindowTheme(c.Handle, "DarkMode_Explorer", null); } catch { } }
        if (c.IsHandleCreated) Set(); else c.HandleCreated += (_, _) => Set();
    }

    public static void Text2(Graphics g, string s, Font f, Rectangle r, Color c, TextFormatFlags flags) =>
        TextRenderer.DrawText(g, s, f, r, c, flags | TextFormatFlags.NoPadding);
}

/// <summary>Base for the owner-drawn controls: double-buffered, painted over the parent's colour.</summary>
abstract class Drawn : Control
{
    protected Drawn()
    {
        SetStyle(ControlStyles.AllPaintingInWmPaint | ControlStyles.OptimizedDoubleBuffer | ControlStyles.UserPaint |
                 ControlStyles.ResizeRedraw, true);
    }
    protected Graphics Begin(PaintEventArgs e)
    {
        var g = e.Graphics; g.Clear(Parent?.BackColor ?? Theme.Bg);
        g.SmoothingMode = SmoothingMode.AntiAlias; g.TextRenderingHint = System.Drawing.Text.TextRenderingHint.ClearTypeGridFit;
        return g;
    }
}

/// <summary>A rounded card: a big heading, a grey line under it, then a column of controls. The card lays its own
/// controls out top to bottom (stretched ones take the full width) and works out its own height.</summary>
sealed class Card : Panel
{
    readonly List<(Control c, bool stretch, int gap)> items = new();
    public readonly string Heading, Subtitle;
    public bool Fill;          // in a column, take whatever height is left (the Grow control takes it)
    Control grow; int growBase;
    public Control Grow { get => grow; set { grow = value; growBase = value.Height; } }
    /// <summary>Hide or show one of the card's controls (or a card) and close the gap.</summary>
    public static void Show(Control c, bool show) { c.Tag = show ? null : "off"; c.Visible = show; }
    public static bool Shown(Control c) => c.Tag as string != "off";
    public int Pad = 22;
    public Card(string heading = null, string subtitle = null)
    {
        Heading = heading; Subtitle = subtitle; DoubleBuffered = true; BackColor = Theme.Card;
        SetStyle(ControlStyles.ResizeRedraw, true);
    }
    public Card Add(Control c, bool stretch = false, int gap = 10)
    {
        items.Add((c, stretch, gap)); Controls.Add(c);
        if (c is not Field) c.BackColor = Theme.Card;
        if (c is Label l && l.ForeColor == SystemColors.ControlText) l.ForeColor = Theme.Text;
        return this;
    }
    int Top0 => Pad - 4 + (Heading != null ? 30 : 0) + (Subtitle != null ? 22 : 0) + (Heading != null ? 8 : 0);

    /// <summary>Places the controls for this width; returns the card's natural height. A Fill card's last stretched
    /// control takes the room left when the card is given more height than that.</summary>
    public int Arrange(int width, int height = 0)
    {
        int inner = width - Pad * 2, y = Top0, n = 0;
        if (grow != null) grow.Height = growBase;
        foreach (var (c, stretch, gap) in items)
        {
            if (!Shown(c)) continue;
            if (n++ > 0) y += gap;
            if (stretch) c.Width = inner;
            if (c is Label l && l.AutoSize) { l.MaximumSize = new Size(inner, 0); }
            if (c is FlowLayoutPanel f) { f.Width = inner; f.Height = f.GetPreferredSize(new Size(inner, 0)).Height; }
            if (c is Info info) info.Height = info.Measure(inner);
            c.Location = new Point(Pad, y);
            y += c.Height;
        }
        int natural = y + Pad;
        if (Fill && grow != null && height > natural) { grow.Height += height - natural; natural = height; }
        return natural;
    }
    protected override void OnPaintBackground(PaintEventArgs e)
    {
        var g = e.Graphics; g.Clear(Parent?.BackColor ?? Theme.Bg); g.SmoothingMode = SmoothingMode.AntiAlias;
        using (var p = Theme.Round(new RectangleF(0.5f, 0.5f, Width - 1.5f, Height - 1.5f), 18))
        {
            using var b = new SolidBrush(Theme.Card); g.FillPath(b, p);
            using var pen = new Pen(Theme.Border); g.DrawPath(pen, p);
        }
        int y = Pad - 4;
        if (Heading != null) { Theme.Text2(g, Heading, Theme.Heading, new Rectangle(Pad, y, Width - Pad * 2, 30), Theme.Text, TextFormatFlags.Left | TextFormatFlags.Top | TextFormatFlags.EndEllipsis); y += 30; }
        if (Subtitle != null) { Theme.Text2(g, Subtitle, Theme.Body, new Rectangle(Pad, y, Width - Pad * 2, 22), Theme.Sub, TextFormatFlags.Left | TextFormatFlags.Top | TextFormatFlags.EndEllipsis); }
    }
}

/// <summary>A one-pixel line across a card.</summary>
sealed class Divider : Drawn
{
    public Divider() { Height = 1; }
    protected override void OnPaint(PaintEventArgs e) => e.Graphics.Clear(Theme.Border);
}

/// <summary>A flat rounded button. Primary is the big orange pill (Danger the red one); Secondary is a quiet grey
/// one; Icon is a round glyph-only button (the settings cog).</summary>
sealed class Btn : Drawn
{
    public enum Kinds { Primary, Danger, Secondary, Icon, Link }
    Kinds kind;
    public Kinds Kind { get => kind; set { kind = value; Font = value is Kinds.Primary or Kinds.Danger ? new Font(Theme.Family, 12f, FontStyle.Bold) : Theme.Body; Invalidate(); } }
    public string Glyph;
    bool hover, down;
    public Btn(string text, Kinds kind = Kinds.Secondary, string glyph = null)
    {
        Text = text; Glyph = glyph; Kind = kind; Cursor = Cursors.Hand; TabStop = true; Margin = new Padding(0, 0, 8, 6);
        SetStyle(ControlStyles.Selectable, true);
        Size = GetPreferredSize(Size.Empty);
        AccessibleRole = AccessibleRole.PushButton; AccessibleName = text ?? glyph;
    }
    public override Size GetPreferredSize(Size proposed)
    {
        if (Kind == Kinds.Icon) return new Size(42, 42);
        var t = TextRenderer.MeasureText(Text ?? "", Font);
        int g = Glyph != null ? 24 : 0;
        return Kind switch
        {
            Kinds.Primary or Kinds.Danger => new Size(t.Width + 60, 52),
            Kinds.Link => new Size(t.Width + g + 4, 28),
            _ => new Size(t.Width + g + 32, 36),
        };
    }
    protected override void OnTextChanged(EventArgs e)
    {
        base.OnTextChanged(e); AccessibleName = Text;
        if (Kind is not (Kinds.Primary or Kinds.Danger)) Size = GetPreferredSize(Size.Empty);
        Invalidate(); Parent?.PerformLayout();
    }
    protected override void OnMouseEnter(EventArgs e) { hover = true; Invalidate(); base.OnMouseEnter(e); }
    protected override void OnMouseLeave(EventArgs e) { hover = down = false; Invalidate(); base.OnMouseLeave(e); }
    protected override void OnMouseDown(MouseEventArgs e) { down = true; Invalidate(); base.OnMouseDown(e); }
    protected override void OnMouseUp(MouseEventArgs e) { down = false; Invalidate(); base.OnMouseUp(e); }
    protected override void OnEnabledChanged(EventArgs e) { Invalidate(); base.OnEnabledChanged(e); }
    protected override void OnGotFocus(EventArgs e) { Invalidate(); base.OnGotFocus(e); }
    protected override void OnLostFocus(EventArgs e) { Invalidate(); base.OnLostFocus(e); }
    protected override void OnKeyDown(KeyEventArgs e) { if (e.KeyCode is Keys.Enter or Keys.Space && Enabled) OnClick(EventArgs.Empty); base.OnKeyDown(e); }
    protected override void OnPaint(PaintEventArgs e)
    {
        var g = Begin(e);
        var r = new RectangleF(0.5f, 0.5f, Width - 1.5f, Height - 1.5f);
        Color fore;
        using (var p = Theme.Round(r, Kind is Kinds.Secondary ? 10 : Height / 2f))
        {
            switch (Kind)
            {
                case Kinds.Primary:
                case Kinds.Danger:
                    if (!Enabled) { using var b = new SolidBrush(Theme.Track); g.FillPath(b, p); fore = Theme.Sub; break; }
                    Color a = Kind == Kinds.Primary ? Theme.Accent : Theme.Bad, z = Kind == Kinds.Primary ? Theme.Accent2 : Theme.Bad2;
                    if (hover) { a = ControlPaint.Light(a, 0.1f); z = ControlPaint.Light(z, 0.1f); }
                    if (down) { a = ControlPaint.Dark(a, 0.08f); z = ControlPaint.Dark(z, 0.08f); }
                    using (var b = new LinearGradientBrush(new RectangleF(0, 0, Width, Height), a, z, 0f)) g.FillPath(b, p);
                    fore = Color.White; break;
                case Kinds.Icon:
                    { using var b = new SolidBrush(hover ? Theme.SecondaryHover : Theme.Card); g.FillPath(b, p); using var pen = new Pen(Theme.Border); g.DrawPath(pen, p); }
                    fore = Theme.Text; break;
                case Kinds.Link:
                    fore = !Enabled ? Theme.Sub : hover ? Theme.Accent2 : Theme.Accent; break;
                default:
                    { using var b = new SolidBrush(down ? Theme.Track : hover ? Theme.SecondaryHover : Theme.Secondary); g.FillPath(b, p); }
                    fore = Enabled ? Theme.Text : Theme.Sub; break;
            }
            if (Focused && ShowFocusCues && Kind != Kinds.Link) { using var f = new Pen(Theme.Accent, 2); g.DrawPath(f, p); }
        }
        if (Kind == Kinds.Icon)
        {
            using var f = Theme.Icon(15f);
            Theme.Text2(g, Glyph, f, ClientRectangle, fore, TextFormatFlags.HorizontalCenter | TextFormatFlags.VerticalCenter);
            return;
        }
        var tsz = TextRenderer.MeasureText(Text ?? "", Font);
        int gw = Glyph != null ? 24 : 0, x = Kind == Kinds.Link ? 0 : (Width - tsz.Width - gw) / 2;
        if (Glyph != null) { using var f = Theme.Icon(11f); Theme.Text2(g, Glyph, f, new Rectangle(x, 0, 20, Height), fore, TextFormatFlags.VerticalCenter | TextFormatFlags.HorizontalCenter); }
        Theme.Text2(g, Text ?? "", Font, new Rectangle(x + gw, 0, tsz.Width + 4, Height), fore, TextFormatFlags.VerticalCenter | TextFormatFlags.Left);
    }
}

/// <summary>The big round status light: a soft disc with a ring that fills as work goes on, a glyph (or the
/// percentage) in the middle, and the status in large type beside it.</summary>
sealed class StatusOrb : Drawn
{
    public enum Looks { Checking, Ready, Needs, Busy, Done, Failed }
    Looks look = Looks.Checking; int pct; string words = "Checking…";
    public StatusOrb() { Height = 98; AccessibleRole = AccessibleRole.StatusBar; }
    public void Show(Looks l, string w, int p = 0) { look = l; words = w; pct = Math.Clamp(p, 0, 100); AccessibleName = w; Invalidate(); }
    public int Percent { set { pct = Math.Clamp(value, 0, 100); Invalidate(); } }
    protected override void OnPaint(PaintEventArgs e)
    {
        var g = Begin(e);
        (Color main, Color soft, string glyph) = look switch
        {
            Looks.Ready => (Theme.Good, Theme.GoodSoft, ""),
            Looks.Done => (Theme.Good, Theme.GoodSoft, ""),
            Looks.Needs => (Theme.Warn, Theme.WarnSoft, ""),
            Looks.Failed => (Theme.Bad, Theme.BadSoft, ""),
            Looks.Busy => (Theme.Accent, Theme.AccentSoft, null),
            _ => (Theme.Sub, Theme.Track, ""),
        };
        float d = Height - 8, x = 4, y = 4;
        using (var b = new SolidBrush(soft)) g.FillEllipse(b, x, y, d, d);
        using (var ring = new Pen(Color.FromArgb(90, main), 7f)) g.DrawEllipse(ring, x + 4, y + 4, d - 8, d - 8);
        if (look == Looks.Busy && pct > 0)
            using (var arc = new Pen(main, 7f) { StartCap = LineCap.Round, EndCap = LineCap.Round })
                g.DrawArc(arc, x + 4, y + 4, d - 8, d - 8, -90, 360f * pct / 100f);
        var mid = new Rectangle((int)x, (int)y, (int)d, (int)d);
        if (glyph != null)
        {
            using var disc = new SolidBrush(main); g.FillEllipse(disc, x + d / 2 - 22, y + d / 2 - 22, 44, 44);
            using var f = Theme.Icon(18f);
            Theme.Text2(g, glyph, f, mid, Color.White, TextFormatFlags.HorizontalCenter | TextFormatFlags.VerticalCenter);
        }
        else Theme.Text2(g, pct + "%", Theme.Big, mid, Theme.Text, TextFormatFlags.HorizontalCenter | TextFormatFlags.VerticalCenter);
        Theme.Text2(g, words, Theme.Big, new Rectangle((int)(d + 28), 0, Width - (int)d - 30, Height), Theme.Text,
            TextFormatFlags.VerticalCenter | TextFormatFlags.Left | TextFormatFlags.WordBreak | TextFormatFlags.EndEllipsis);
    }
}

/// <summary>A line of small grey text with a glyph in front (the "i" under the status, say).</summary>
sealed class Info : Drawn
{
    public string Glyph = "";
    const TextFormatFlags Wrap = TextFormatFlags.WordBreak | TextFormatFlags.Left | TextFormatFlags.Top;
    public Info() { Height = 22; }
    /// <summary>How tall the text needs to be at this width (it wraps onto more lines when long).</summary>
    public int Measure(int width) => string.IsNullOrEmpty(Text) ? 22 :
        Math.Max(22, TextRenderer.MeasureText(Text, Theme.Body, new Size(Math.Max(40, width - 28), 0), Wrap | TextFormatFlags.NoPadding).Height + 3);
    protected override void OnTextChanged(EventArgs e)
    {
        base.OnTextChanged(e); Invalidate();
        if (Measure(Width) != Height) Parent?.Parent?.PerformLayout();
    }
    protected override void OnPaint(PaintEventArgs e)
    {
        var g = Begin(e);
        if (string.IsNullOrEmpty(Text)) return;
        using var f = Theme.Icon(11f);
        Theme.Text2(g, Glyph, f, new Rectangle(0, 0, 20, 22), Theme.Sub, TextFormatFlags.VerticalCenter);
        Theme.Text2(g, Text, Theme.Body, new Rectangle(28, 2, Width - 28, Height - 2), Theme.Sub, Wrap | TextFormatFlags.EndEllipsis);
    }
}

/// <summary>A detail line: an orange glyph, a small grey label and the value under it in larger type. Clickable
/// when it has a Click handler.</summary>
sealed class Detail : Drawn
{
    public string Glyph, Label, Value;
    bool hover;
    public bool Clickable { set => Cursor = value ? Cursors.Hand : Cursors.Default; }
    public Detail(string glyph, string label) { Glyph = glyph; Label = label; Height = 48; AccessibleRole = AccessibleRole.StaticText; }
    public void Set(string v) { Value = v; AccessibleName = Label + ": " + v; Invalidate(); }
    protected override void OnMouseEnter(EventArgs e) { hover = Cursor == Cursors.Hand; Invalidate(); base.OnMouseEnter(e); }
    protected override void OnMouseLeave(EventArgs e) { hover = false; Invalidate(); base.OnMouseLeave(e); }
    protected override void OnPaint(PaintEventArgs e)
    {
        var g = Begin(e);
        if (hover) { using var p = Theme.Round(new RectangleF(-6, 0, Width + 5, Height - 1), 10); using var b = new SolidBrush(Theme.Secondary); g.FillPath(b, p); }
        using (var b = new SolidBrush(Theme.AccentSoft)) using (var p = Theme.Round(new RectangleF(0, 6, 36, 36), 10)) g.FillPath(b, p);
        using (var f = Theme.Icon(14f)) Theme.Text2(g, Glyph, f, new Rectangle(0, 6, 36, 36), Theme.Accent, TextFormatFlags.HorizontalCenter | TextFormatFlags.VerticalCenter);
        Theme.Text2(g, Label, Theme.Small, new Rectangle(50, 3, Width - 54, 20), Theme.Sub, TextFormatFlags.Left | TextFormatFlags.EndEllipsis);
        Theme.Text2(g, Value ?? "", Theme.Value, new Rectangle(50, 21, Width - 54, 26), Theme.Text, TextFormatFlags.Left | TextFormatFlags.EndEllipsis | TextFormatFlags.PathEllipsis);
        if (Cursor == Cursors.Hand) { using var f = Theme.Icon(10f); Theme.Text2(g, "", f, new Rectangle(Width - 20, 0, 18, Height), Theme.Sub, TextFormatFlags.VerticalCenter); }
    }
}

/// <summary>The big rounded box to drop an app on (or click to choose one).</summary>
sealed class DropZone : Drawn
{
    string title = "Drop an Android app here", hint = "or click to choose one  ·  APK, XAPK, APKM, APKS or AAB";
    bool picked, hover;
    public DropZone() { AllowDrop = true; Cursor = Cursors.Hand; Height = 116; AccessibleRole = AccessibleRole.PushButton; AccessibleName = title; TabStop = true; SetStyle(ControlStyles.Selectable, true); }
    public void Show(string t, string h, bool p) { title = t; hint = h; picked = p; AccessibleName = t; Invalidate(); }
    public void Hover(bool h) { hover = h; Invalidate(); }
    protected override void OnMouseEnter(EventArgs e) { Hover(true); base.OnMouseEnter(e); }
    protected override void OnMouseLeave(EventArgs e) { Hover(false); base.OnMouseLeave(e); }
    protected override void OnKeyDown(KeyEventArgs e) { if (e.KeyCode is Keys.Enter or Keys.Space) OnClick(EventArgs.Empty); base.OnKeyDown(e); }
    protected override void OnPaint(PaintEventArgs e)
    {
        var g = Begin(e);
        using (var p = Theme.Round(new RectangleF(1, 1, Width - 3, Height - 3), 14))
        {
            using var b = new SolidBrush(hover || picked ? Theme.AccentSoft : Theme.Field); g.FillPath(b, p);
            using var pen = new Pen(hover || picked ? Theme.Accent : Theme.FieldBorder, 1.6f) { DashStyle = picked ? DashStyle.Solid : DashStyle.Dash };
            g.DrawPath(pen, p);
        }
        int cy = Height / 2 - 47;
        using (var c = new SolidBrush(picked ? Theme.Accent : Theme.AccentSoft)) g.FillEllipse(c, Width / 2f - 22, cy, 44, 44);
        using (var f = Theme.Icon(17f))
            Theme.Text2(g, picked ? "" : "", f, new Rectangle(Width / 2 - 22, cy, 44, 44), picked ? Color.White : Theme.Accent, TextFormatFlags.HorizontalCenter | TextFormatFlags.VerticalCenter);
        Theme.Text2(g, title, Theme.Strong, new Rectangle(8, cy + 52, Width - 16, 22), Theme.Text, TextFormatFlags.HorizontalCenter | TextFormatFlags.EndEllipsis);
        Theme.Text2(g, hint, Theme.Small, new Rectangle(8, cy + 74, Width - 16, 20), Theme.Sub, TextFormatFlags.HorizontalCenter | TextFormatFlags.EndEllipsis);
    }
}

/// <summary>Two or more choices in a rounded track, the chosen one raised (like iOS's segmented control).</summary>
sealed class Segmented : Drawn
{
    readonly string[] opts; int sel; int hover = -1;
    public event EventHandler Changed;
    public Segmented(params string[] o) { opts = o; Height = 40; Cursor = Cursors.Hand; TabStop = true; SetStyle(ControlStyles.Selectable, true); AccessibleRole = AccessibleRole.PageTabList; }
    public int Selected { get => sel; set { if (sel == value) return; sel = value; Invalidate(); Changed?.Invoke(this, EventArgs.Empty); } }
    int At(int x) => Math.Clamp(x * opts.Length / Math.Max(1, Width), 0, opts.Length - 1);
    protected override void OnMouseMove(MouseEventArgs e) { int h = At(e.X); if (h != hover) { hover = h; Invalidate(); } base.OnMouseMove(e); }
    protected override void OnMouseLeave(EventArgs e) { hover = -1; Invalidate(); base.OnMouseLeave(e); }
    protected override void OnMouseClick(MouseEventArgs e) { if (Enabled) Selected = At(e.X); base.OnMouseClick(e); }
    protected override void OnKeyDown(KeyEventArgs e)
    {
        if (e.KeyCode == Keys.Left && sel > 0) Selected = sel - 1;
        if (e.KeyCode == Keys.Right && sel < opts.Length - 1) Selected = sel + 1;
        base.OnKeyDown(e);
    }
    protected override bool IsInputKey(Keys k) => k is Keys.Left or Keys.Right || base.IsInputKey(k);
    protected override void OnEnabledChanged(EventArgs e) { Invalidate(); base.OnEnabledChanged(e); }
    protected override void OnGotFocus(EventArgs e) { Invalidate(); base.OnGotFocus(e); }
    protected override void OnLostFocus(EventArgs e) { Invalidate(); base.OnLostFocus(e); }
    protected override void OnPaint(PaintEventArgs e)
    {
        var g = Begin(e);
        using (var p = Theme.Round(new RectangleF(0, 0, Width - 1, Height - 1), Height / 2f)) { using var b = new SolidBrush(Theme.Track); g.FillPath(b, p); }
        float w = (Width - 8f) / opts.Length;
        for (int i = 0; i < opts.Length; i++)
        {
            var r = new RectangleF(4 + i * w, 4, w, Height - 9);
            if (i == sel)
            {
                using var p = Theme.Round(r, r.Height / 2); using var b = new SolidBrush(Theme.Dark ? Theme.SecondaryHover : Color.White); g.FillPath(b, p);
                if (Focused && ShowFocusCues) { using var f = new Pen(Theme.Accent, 2); g.DrawPath(f, p); }
            }
            var c = !Enabled ? Theme.Sub : i == sel ? Theme.Text : hover == i ? Theme.Text : Theme.Sub;
            Theme.Text2(g, opts[i], i == sel ? Theme.Strong : Theme.Body, Rectangle.Round(r), c, TextFormatFlags.HorizontalCenter | TextFormatFlags.VerticalCenter | TextFormatFlags.EndEllipsis);
        }
    }
}

/// <summary>An on/off switch with its words beside it (Windows 11's toggle).</summary>
sealed class Toggle : Drawn
{
    bool on;
    public event EventHandler CheckedChanged;
    public Toggle(string text) { Text = text; Height = 28; Cursor = Cursors.Hand; TabStop = true; SetStyle(ControlStyles.Selectable, true); AccessibleRole = AccessibleRole.CheckButton; AccessibleName = text; }
    public bool Checked { get => on; set { if (on == value) return; on = value; Invalidate(); CheckedChanged?.Invoke(this, EventArgs.Empty); } }
    protected override void OnClick(EventArgs e) { if (Enabled) Checked = !Checked; base.OnClick(e); }
    protected override void OnKeyDown(KeyEventArgs e) { if (e.KeyCode == Keys.Space) OnClick(EventArgs.Empty); base.OnKeyDown(e); }
    protected override void OnEnabledChanged(EventArgs e) { Invalidate(); base.OnEnabledChanged(e); }
    protected override void OnGotFocus(EventArgs e) { Invalidate(); base.OnGotFocus(e); }
    protected override void OnLostFocus(EventArgs e) { Invalidate(); base.OnLostFocus(e); }
    protected override void OnPaint(PaintEventArgs e)
    {
        var g = Begin(e);
        var r = new RectangleF(0.5f, (Height - 22) / 2f, 42, 22);
        using (var p = Theme.Round(r, 11))
        {
            var fill = !Enabled ? Theme.Track : on ? Theme.Accent : Theme.Field;
            using var b = new SolidBrush(fill); g.FillPath(b, p);
            if (!on || !Enabled) { using var pen = new Pen(Theme.FieldBorder, 1.2f); g.DrawPath(pen, p); }
            if (Focused && ShowFocusCues) { using var f = new Pen(Theme.Accent, 2); g.DrawPath(f, p); }
        }
        float kd = on ? 14 : 12, kx = on ? r.Right - 4 - kd : r.X + 5;
        using (var k = new SolidBrush(on && Enabled ? Color.White : Theme.Sub)) g.FillEllipse(k, kx, r.Y + (r.Height - kd) / 2, kd, kd);
        Theme.Text2(g, Text ?? "", Theme.Body, new Rectangle(54, 0, Width - 54, Height), Enabled ? Theme.Text : Theme.Sub, TextFormatFlags.VerticalCenter | TextFormatFlags.EndEllipsis);
    }
}

/// <summary>A text box in a rounded field, with an orange underline while you type in it.</summary>
sealed class Field : Panel
{
    public readonly TextBox Box;
    public Field(TextBox box, int width = 300, int height = 38)
    {
        Box = box; DoubleBuffered = true; Width = width; Height = height; Padding = new Padding(12, 10, 12, 4);
        Margin = new Padding(0, 0, 8, 6); BackColor = Theme.Field;
        box.BorderStyle = BorderStyle.None; box.BackColor = Theme.Field; box.ForeColor = Theme.Text; box.Font = box.Multiline ? Theme.Mono : Theme.Body; box.Dock = DockStyle.Fill;
        if (box.Multiline) Theme.Scrollbars(box);
        Controls.Add(box);
        box.GotFocus += (_, _) => Invalidate(); box.LostFocus += (_, _) => Invalidate();
        Click += (_, _) => box.Focus();
        SetStyle(ControlStyles.ResizeRedraw, true);
    }
    protected override void OnPaintBackground(PaintEventArgs e)
    {
        var g = e.Graphics; g.Clear(Parent?.BackColor ?? Theme.Card); g.SmoothingMode = SmoothingMode.AntiAlias;
        using var p = Theme.Round(new RectangleF(0.5f, 0.5f, Width - 1.5f, Height - 1.5f), 10);
        using var b = new SolidBrush(Theme.Field); g.FillPath(b, p);
        using var pen = new Pen(Theme.FieldBorder); g.DrawPath(pen, p);
        if (Box.Focused && !Box.Multiline) { using var u = new Pen(Theme.Accent, 2); g.DrawLine(u, 8, Height - 1.5f, Width - 9, Height - 1.5f); }
    }
}

/// <summary>A row of controls inside a card, wrapping when the window is narrow.</summary>
sealed class Row : FlowLayoutPanel
{
    public Row(params Control[] c)
    {
        AutoSize = false; WrapContents = true; FlowDirection = FlowDirection.LeftToRight; BackColor = Theme.Card; Margin = Padding.Empty;
        foreach (var x in c) { if (x is Label l) { l.ForeColor = l.ForeColor == SystemColors.ControlText ? Theme.Text : l.ForeColor; l.BackColor = Theme.Card; } }
        Controls.AddRange(c);
    }
}

/// <summary>A page: the big title (and a button at the right), then the cards in one column, or two side by side
/// when the window is wide. Scrolls when it doesn't fit.</summary>
sealed class Page : Panel
{
    readonly Control headerRight, headerLeft; readonly string title;
    readonly List<Card> left = new(), right = new();
    public Page(string title, Control headerRight, Control headerLeft = null)
    {
        this.title = title; this.headerRight = headerRight; this.headerLeft = headerLeft;
        Dock = DockStyle.Fill; AutoScroll = true; BackColor = Theme.Bg; DoubleBuffered = true;
        if (headerRight != null) Controls.Add(headerRight);
        if (headerLeft != null) Controls.Add(headerLeft);
        Theme.Scrollbars(this);
        SetStyle(ControlStyles.ResizeRedraw, true);
    }
    List<Card> one;
    /// <summary>The order of the cards when the window is too narrow for two columns.</summary>
    public void OneColumn(params Card[] c) => one = c.ToList();
    public void AddLeft(params Card[] c) { foreach (var x in c) { left.Add(x); Controls.Add(x); Hook(x); } }
    public void AddRight(params Card[] c) { foreach (var x in c) { right.Add(x); Controls.Add(x); Hook(x); } }
    void Hook(Card c) { foreach (Control x in c.Controls) { x.VisibleChanged += (_, _) => Relayout(); x.SizeChanged += (_, _) => { if (!busy) Relayout(); }; } }
    bool busy, queued;
    public void Relayout()
    {
        if (queued || !IsHandleCreated) { if (!IsHandleCreated) PerformLayout(); return; }
        queued = true; BeginInvoke(() => { queued = false; PerformLayout(); });
    }
    const int M = 24, G = 14, HeaderH = 74;
    protected override void OnLayout(LayoutEventArgs e)
    {
        base.OnLayout(e);
        if (busy) return; busy = true;
        try
        {
            // The width always leaves room for the scrollbar, so the cards are the same width whether or not it
            // shows. Otherwise a line that wraps only at the narrower width can make the scrollbar come and go
            // for ever (each layout undoing the last one).
            int sy = AutoScrollPosition.Y, w = Width - SystemInformation.VerticalScrollBarWidth - M * 2 + 8, viewH = ClientSize.Height;
            if (headerRight != null) headerRight.Location = new Point(M + w - headerRight.Width, sy + 26);
            if (headerLeft != null) headerLeft.Location = new Point(M - 6, sy + 28);
            bool two = w >= 820 && right.Count > 0;
            int bottom;
            if (two)
            {
                int cw = (w - G) / 2;
                int lb = Column(left, M, cw, sy, viewH), rb = Column(right, M + cw + G, cw, sy, viewH);
                bottom = Math.Max(lb, rb);
            }
            else bottom = Column(one ?? left.Concat(right).ToList(), M, w, sy, 0);
            var min = new Size(0, bottom - sy + 12);
            if (AutoScrollMinSize != min) AutoScrollMinSize = min;
        }
        finally { busy = false; }
    }
    int Column(List<Card> cards, int x, int w, int sy, int fillTo)
    {
        int y = sy + HeaderH;
        foreach (var c in cards)
        {
            if (!Card.Shown(c)) continue;
            int h = c.Arrange(w);
            if (c.Fill && fillTo > 0 && c == cards.Last(Card.Shown)) h = c.Arrange(w, Math.Max(h, sy + fillTo - M - y));
            c.SetBounds(x, y, w, h); c.Invalidate();
            y += h + G;
        }
        return y - G;
    }
    protected override void OnPaint(PaintEventArgs e)
    {
        base.OnPaint(e);
        var g = e.Graphics; g.TextRenderingHint = System.Drawing.Text.TextRenderingHint.ClearTypeGridFit;
        int x = headerLeft != null ? M + 54 : M;
        TextRenderer.DrawText(g, title, Theme.Title, new Point(x - 4, AutoScrollPosition.Y + 18), Theme.Text, TextFormatFlags.NoPadding);
    }
    protected override void OnScroll(ScrollEventArgs se) { base.OnScroll(se); Invalidate(); }
    protected override void OnMouseWheel(MouseEventArgs e) { base.OnMouseWheel(e); Invalidate(); }
}
