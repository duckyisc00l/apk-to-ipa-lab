SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- ContentResolver.openInputStream null://null
- android.database.DatabaseUtils.cursorDoubleToCursorValues()

## Exploring (taps on the app's screens)
- tap 'Swipe left to continue…' -> nothing changed
- tap 'assets, and investments.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 25 views measured
- one-view relayout: 0.09 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 1.0 ms, worst 1.0 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(138,'Tanzanian shilling','','','.',' ','','',1,1,'TZS','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(138,'Tanzanian shilling','','','.',' ','','',1,1,'TZS','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(139,'Thai baht','฿','','.',' ','','',100,1,'THB','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(139,'Thai baht','฿','','.',' ','','',100,1,'THB','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(140,'Trinidad & Tobago dollar','TT$','','.',' ','','',100,1,'TTD','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(140,'Trinidad & Tobago dollar','TT$','','.',' ','','',100,1,'TTD','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(141,'Tunisian dinar','DT','','.',' ','','',100,1,'TND','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(141,'Tunisian dinar','DT','','.',' ','','',100,1,'TND','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(142,'Turkish lira','₺','','.',' ','','',100,1,'TRY','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(142,'Turkish lira','₺','','.',' ','','',100,1,'TRY','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(143,'Turkmenistani manat','m','','.',' ','','',100,1,'TMT','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(143,'Turkmenistani manat','m','','.',' ','','',100,1,'TMT','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(144,'Ugandan shilling','USh','','.',' ','','',1,1,'UGX','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(144,'Ugandan shilling','USh','','.',' ','','',1,1,'UGX','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(145,'UAE dirham','','','.',' ','','',100,1,'AED','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(145,'UAE dirham','','','.',' ','','',100,1,'AED','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(146,'Uruguayan peso','$U','','.',' ','','',100,1,'UYU','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(146,'Uruguayan peso','$U','','.',' ','','',100,1,'UYU','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(147,'Uzbekistani som','','','.',' ','','',1,1,'UZS','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(147,'Uzbekistani som','','','.',' ','','',1,1,'UZS','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(148,'Vanuatu vatu','VT','','.',' ','','',100,1,'VUV','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(148,'Vanuatu vatu','VT','','.',' ','','',100,1,'VUV','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(149,'Vietnamese dong','₫','','.',' ','','',1,1,'VND','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(149,'Vietnamese dong','₫','','.',' ','','',1,1,'VND','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(150,'Samoan tala','WS$','','.',' ','','',100,1,'WST','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(150,'Samoan tala','WS$','','.',' ','','',100,1,'WST','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(151,'Yemeni rial','','','.',' ','','',1,1,'YER','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(151,'Yemeni rial','','','.',' ','','',1,1,'YER','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(152,'Venezuelan bolívar (2008-2018)','Bs.','','.',',','bolívar','céntimos',100,1,'VEF','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(152,'Venezuelan bolívar (2008-2018)','Bs.','','.',',','bolívar','céntimos',100,1,'VEF','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(153,'Bitcoin','Ƀ','','.',',','','',100000000,1,'BTC','Crypto')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(153,'Bitcoin','Ƀ','','.',',','','',100000000,1,'BTC','Crypto')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(154,'Belarusian ruble','BYN','','.',',','','',100,1,'BYN','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(154,'Belarusian ruble','BYN','','.',',','','',100,1,'BYN','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(155,'Cuban convertible peso','$','','.',',','','',100,1,'CUC','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(155,'Cuban convertible peso','$','','.',',','','',100,1,'CUC','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(156,'Cuban peso','$','','.',',','','',100,1,'CUP','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(156,'Cuban peso','$','','.',',','','',100,1,'CUP','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(157,'Mauritanian ouguiya','MRU','','.',',','','',100,1,'MRU','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(157,'Mauritanian ouguiya','MRU','','.',',','','',100,1,'MRU','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(158,'Mozambican metical','MZN','','.',',','','',100,1,'MZN','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(158,'Mozambican metical','MZN','','.',',','','',100,1,'MZN','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(159,'Sierra Leonean leone','SLE','','.',',','','',100,1,'SLE','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(159,'Sierra Leonean leone','SLE','','.',',','','',100,1,'SLE','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(160,'South Sudanese pound','£','','.',',','','',100,1,'SSP','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(160,'South Sudanese pound','£','','.',',','','',100,1,'SSP','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(161,'São Tomé & Príncipe dobra','Db','','.',',','','',100,1,'STN','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(161,'São Tomé & Príncipe dobra','Db','','.',',','','',100,1,'STN','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(162,'Salvadoran colón','SVC','','.',',','','',100,1,'SVC','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(162,'Salvadoran colón','SVC','','.',',','','',100,1,'SVC','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(163,'Tongan paʻanga','T$','','.',',','','',100,1,'TOP','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(163,'Tongan paʻanga','T$','','.',',','','',100,1,'TOP','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(164,'Uruguayan nominal wage index unit','UYW','','.',',','','',10000,1,'UYW','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(164,'Uruguayan nominal wage index unit','UYW','','.',',','','',10000,1,'UYW','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(165,'Bolívar soberano','VED','','.',',','','',100,1,'VED','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(165,'Bolívar soberano','VED','','.',',','','',100,1,'VED','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(166,'Venezuelan bolívar','VES','','.',',','','',100,1,'VES','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(166,'Venezuelan bolívar','VES','','.',',','','',100,1,'VES','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(167,'Zambian kwacha','ZK','','.',',','','',100,1,'ZMW','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(167,'Zambian kwacha','ZK','','.',',','','',100,1,'ZMW','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(168,'Zimbabwean dollar (2009)','ZWL','','.',',','','',100,1,'ZWL','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(168,'Zimbabwean dollar (2009)','ZWL','','.',',','','',100,1,'ZWL','Fiat')
D/w31: 

-- Describe INFOTABLE_V1
CREATE TABLE INFOTABLE_V1(
INFOID integer not null primary key
, INFONAME TEXT COLLATE NOCASE NOT NULL UNIQUE
, INFOVALUE TEXT NOT NULL
)
D/w31: 

-- Describe INFOTABLE_V1
CREATE TABLE INFOTABLE_V1(
INFOID integer not null primary key
, INFONAME TEXT COLLATE NOCASE NOT NULL UNIQUE
, INFOVALUE TEXT NOT NULL
)
D/w31: 
CREATE INDEX IDX_INFOTABLE_INFONAME ON INFOTABLE_V1(INFONAME)
D/w31: 
CREATE INDEX IDX_INFOTABLE_INFONAME ON INFOTABLE_V1(INFONAME)
D/w31: 

INSERT INTO INFOTABLE_V1 VALUES(1, 'DATAVERSION', '3')
D/w31: 

INSERT INTO INFOTABLE_V1 VALUES(1, 'DATAVERSION', '3')
D/w31: 

-- Describe PAYEE_V1
CREATE TABLE PAYEE_V1(
PAYEEID integer primary key
, PAYEENAME TEXT COLLATE NOCASE NOT NULL UNIQUE
, CATEGID integer
, NUMBER TEXT
, WEBSITE TEXT
, NOTES TEXT
, ACTIVE integer
, PATTERN TEXT DEFAULT ''
)
D/w31: 

-- Describe PAYEE_V1
CREATE TABLE PAYEE_V1(
PAYEEID integer primary key
, PAYEENAME TEXT COLLATE NOCASE NOT NULL UNIQUE
, CATEGID integer
, NUMBER TEXT
, WEBSITE TEXT
, NOTES TEXT
, ACTIVE integer
, PATTERN TEXT DEFAULT ''
)
D/w31: 
CREATE INDEX IDX_PAYEE_INFONAME ON PAYEE_V1(PAYEENAME)
D/w31: 
CREATE INDEX IDX_PAYEE_INFONAME ON PAYEE_V1(PAYEENAME)
D/w31: 

-- Describe SPLITTRANSACTIONS_V1
CREATE TABLE SPLITTRANSACTIONS_V1(
SPLITTRANSID integer primary key
, TRANSID integer NOT NULL
, CATEGID integer
, SPLITTRANSAMOUNT numeric
, NOTES TEXT
)
D/w31: 

-- Describe SPLITTRANSACTIONS_V1
CREATE TABLE SPLITTRANSACTIONS_V1(
SPLITTRANSID integer primary key
, TRANSID integer NOT NULL
, CATEGID integer
, SPLITTRANSAMOUNT numeric
, NOTES TEXT
)
D/w31: 
CREATE INDEX IDX_SPLITTRANSACTIONS_TRANSID ON SPLITTRANSACTIONS_V1(TRANSID)
D/w31: 
CREATE INDEX IDX_SPLITTRANSACTIONS_TRANSID ON SPLITTRANSACTIONS_V1(TRANSID)
D/w31: 

-- Describe STOCK_V1
CREATE TABLE STOCK_V1(
STOCKID integer primary key
, HELDAT integer
, PURCHASEDATE TEXT NOT NULL
, STOCKNAME TEXT COLLATE NOCASE NOT NULL
, SYMBOL TEXT
, NUMSHARES numeric
, PURCHASEPRICE numeric NOT NULL
, NOTES TEXT
, CURRENTPRICE numeric NOT NULL
, VALUE numeric
, COMMISSION numeric
)
D/w31: 

-- Describe STOCK_V1
CREATE TABLE STOCK_V1(
STOCKID integer primary key
, HELDAT integer
, PURCHASEDATE TEXT NOT NULL
, STOCKNAME TEXT COLLATE NOCASE NOT NULL
, SYMBOL TEXT
, NUMSHARES numeric
, PURCHASEPRICE numeric NOT NULL
, NOTES TEXT
, CURRENTPRICE numeric NOT NULL
, VALUE numeric
, COMMISSION numeric
)
D/w31: 
CREATE INDEX IDX_STOCK_HELDAT ON STOCK_V1(HELDAT)
D/w31: 
CREATE INDEX IDX_STOCK_HELDAT ON STOCK_V1(HELDAT)
D/w31: 

-- Describe STOCKHISTORY_V1
CREATE TABLE STOCKHISTORY_V1(
HISTID integer primary key
, SYMBOL TEXT NOT NULL
, DATE TEXT NOT NULL
, VALUE numeric NOT NULL
, UPDTYPE integer
, UNIQUE(SYMBOL, DATE)
)
D/w31: 

-- Describe STOCKHISTORY_V1
CREATE TABLE STOCKHISTORY_V1(
HISTID integer primary key
, SYMBOL TEXT NOT NULL
, DATE TEXT NOT NULL
, VALUE numeric NOT NULL
, UPDTYPE integer
, UNIQUE(SYMBOL, DATE)
)
D/w31: 
CREATE INDEX IDX_STOCKHISTORY_SYMBOL ON STOCKHISTORY_V1(SYMBOL)
D/w31: 
CREATE INDEX IDX_STOCKHISTORY_SYMBOL ON STOCKHISTORY_V1(SYMBOL)
D/w31: 

-- Describe REPORT_V1
create table REPORT_V1(
REPORTID integer not null primary key
, REPORTNAME TEXT COLLATE NOCASE NOT NULL UNIQUE
, GROUPNAME TEXT COLLATE NOCASE
, ACTIVE integer
, SQLCONTENT TEXT
, LUACONTENT TEXT
, TEMPLATECONTENT TEXT
, DESCRIPTION TEXT
)
D/w31: 

-- Describe REPORT_V1
create table REPORT_V1(
REPORTID integer not null primary key
, REPORTNAME TEXT COLLATE NOCASE NOT NULL UNIQUE
, GROUPNAME TEXT COLLATE NOCASE
, ACTIVE integer
, SQLCONTENT TEXT
, LUACONTENT TEXT
, TEMPLATECONTENT TEXT
, DESCRIPTION TEXT
)
D/w31: 
CREATE INDEX INDEX_REPORT_NAME ON REPORT_V1(REPORTNAME)
D/w31: 
CREATE INDEX INDEX_REPORT_NAME ON REPORT_V1(REPORTNAME)
D/w31: 

-- Describe ATTACHMENT_V1
CREATE TABLE ATTACHMENT_V1 (
ATTACHMENTID INTEGER NOT NULL PRIMARY KEY
, REFTYPE TEXT NOT NULL /* Transaction, Stock, Asset, Bank Account, Repeating Transaction, Payee */
, REFID INTEGER NOT NULL
, DESCRIPTION TEXT COLLATE NOCASE
, FILENAME TEXT NOT NULL COLLATE NOCASE
)
D/w31: 

-- Describe ATTACHMENT_V1
CREATE TABLE ATTACHMENT_V1 (
ATTACHMENTID INTEGER NOT NULL PRIMARY KEY
, REFTYPE TEXT NOT NULL /* Transaction, Stock, Asset, Bank Account, Repeating Transaction, Payee */
, REFID INTEGER NOT NULL
, DESCRIPTION TEXT COLLATE NOCASE
, FILENAME TEXT NOT NULL COLLATE NOCASE
)
D/w31: 
CREATE INDEX IDX_ATTACHMENT_REF ON ATTACHMENT_V1 (REFTYPE, REFID)
D/w31: 
CREATE INDEX IDX_ATTACHMENT_REF ON ATTACHMENT_V1 (REFTYPE, REFID)
D/w31: 

-- Describe CUSTOMFIELD_V1
CREATE TABLE CUSTOMFIELD_V1 (
FIELDID INTEGER NOT NULL PRIMARY KEY
, REFTYPE TEXT NOT NULL /* Transaction, Stock, Asset, Bank Account, Repeating Transaction, Payee */
, DESCRIPTION TEXT COLLATE NOCASE
, TYPE TEXT NOT NULL /* String, Integer, Decimal, Boolean, Date, Time, SingleChoice, MultiChoice */
, PROPERTIES TEXT NOT NULL
)
D/w31: 

-- Describe CUSTOMFIELD_V1
CREATE TABLE CUSTOMFIELD_V1 (
FIELDID INTEGER NOT NULL PRIMARY KEY
, REFTYPE TEXT NOT NULL /* Transaction, Stock, Asset, Bank Account, Repeating Transaction, Payee */
, DESCRIPTION TEXT COLLATE NOCASE
, TYPE TEXT NOT NULL /* String, Integer, Decimal, Boolean, Date, Time, SingleChoice, MultiChoice */
, PROPERTIES TEXT NOT NULL
)
D/w31: 
CREATE INDEX IDX_CUSTOMFIELD_REF ON CUSTOMFIELD_V1 (REFTYPE)
D/w31: 
CREATE INDEX IDX_CUSTOMFIELD_REF ON CUSTOMFIELD_V1 (REFTYPE)
D/w31: 

-- Describe CUSTOMFIELDDATA_V1
CREATE TABLE CUSTOMFIELDDATA_V1 (
FIELDATADID INTEGER NOT NULL PRIMARY KEY
, FIELDID INTEGER NOT NULL
, REFID INTEGER NOT NULL
, CONTENT TEXT
, UNIQUE(FIELDID, REFID)
)
D/w31: 

-- Describe CUSTOMFIELDDATA_V1
CREATE TABLE CUSTOMFIELDDATA_V1 (
FIELDATADID INTEGER NOT NULL PRIMARY KEY
, FIELDID INTEGER NOT NULL
, REFID INTEGER NOT NULL
, CONTENT TEXT
, UNIQUE(FIELDID, REFID)
)
D/w31: 
CREATE INDEX IDX_CUSTOMFIELDDATA_REF ON CUSTOMFIELDDATA_V1 (FIELDID, REFID)
D/w31: 
CREATE INDEX IDX_CUSTOMFIELDDATA_REF ON CUSTOMFIELDDATA_V1 (FIELDID, REFID)
D/w31: 

-- describe TRANSACTIONLINK_V1
CREATE TABLE TRANSLINK_V1 (
TRANSLINKID  integer NOT NULL primary key
, CHECKINGACCOUNTID integer NOT NULL
, LINKTYPE TEXT NOT NULL /* Asset, Stock */
, LINKRECORDID integer NOT NULL
)
D/w31: 

-- describe TRANSACTIONLINK_V1
CREATE TABLE TRANSLINK_V1 (
TRANSLINKID  integer NOT NULL primary key
, CHECKINGACCOUNTID integer NOT NULL
, LINKTYPE TEXT NOT NULL /* Asset, Stock */
, LINKRECORDID integer NOT NULL
)
D/w31: 
CREATE INDEX IDX_LINKRECORD ON TRANSLINK_V1 (LINKTYPE, LINKRECORDID)
D/w31: 
CREATE INDEX IDX_LINKRECORD ON TRANSLINK_V1 (LINKTYPE, LINKRECORDID)
D/w31: 
CREATE INDEX IDX_CHECKINGACCOUNT ON TRANSLINK_V1 (CHECKINGACCOUNTID)
D/w31: 
CREATE INDEX IDX_CHECKINGACCOUNT ON TRANSLINK_V1 (CHECKINGACCOUNTID)
D/w31: 

-- describe SHAREINFO_V1
CREATE TABLE SHAREINFO_V1 (
SHAREINFOID integer NOT NULL primary key
, CHECKINGACCOUNTID integer NOT NULL
, SHARENUMBER numeric
, SHAREPRICE numeric
, SHARECOMMISSION numeric
, SHARELOT TEXT
)
D/w31: 

-- describe SHAREINFO_V1
CREATE TABLE SHAREINFO_V1 (
SHAREINFOID integer NOT NULL primary key
, CHECKINGACCOUNTID integer NOT NULL
, SHARENUMBER numeric
, SHAREPRICE numeric
, SHARECOMMISSION numeric
, SHARELOT TEXT
)
D/w31: 
CREATE INDEX IDX_SHAREINFO ON SHAREINFO_V1 (CHECKINGACCOUNTID)
D/w31: 
CREATE INDEX IDX_SHAREINFO ON SHAREINFO_V1 (CHECKINGACCOUNTID)
D/w31: 

-- Describe TAG_V1
CREATE TABLE TAG_V1(
TAGID INTEGER PRIMARY KEY
, TAGNAME TEXT COLLATE NOCASE NOT NULL UNIQUE
, ACTIVE INTEGER
)
D/w31: 

-- Describe TAG_V1
CREATE TABLE TAG_V1(
TAGID INTEGER PRIMARY KEY
, TAGNAME TEXT COLLATE NOCASE NOT NULL UNIQUE
, ACTIVE INTEGER
)
D/w31: 
CREATE INDEX IDX_TAGNAME ON TAG_V1 (TAGNAME)
D/w31: 
CREATE INDEX IDX_TAGNAME ON TAG_V1 (TAGNAME)
D/w31: 

-- Describe TAGLINK_V1
CREATE TABLE TAGLINK_V1(
TAGLINKID INTEGER PRIMARY KEY
, REFTYPE TEXT NOT NULL
, REFID INTEGER NOT NULL
, TAGID INTEGER NOT NULL
, FOREIGN KEY (TAGID) REFERENCES TAG_V1 (TAGID)
, UNIQUE(REFTYPE, REFID, TAGID)
)
D/w31: 

-- Describe TAGLINK_V1
CREATE TABLE TAGLINK_V1(
TAGLINKID INTEGER PRIMARY KEY
, REFTYPE TEXT NOT NULL
, REFID INTEGER NOT NULL
, TAGID INTEGER NOT NULL
, FOREIGN KEY (TAGID) REFERENCES TAG_V1 (TAGID)
, UNIQUE(REFTYPE, REFID, TAGID)
)
D/w31: 
CREATE INDEX IDX_TAGLINK ON TAGLINK_V1 (REFTYPE, REFID, TAGID)
D/w31: 
CREATE INDEX IDX_TAGLINK ON TAGLINK_V1 (REFTYPE, REFID, TAGID)
D/w31: Actual DB version is 20
D/w31: Actual DB version is 20
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Rows returned: 0
V/MmxContentProvider: Rows returned: 0
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/currencyformats
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/currencyformats
V/MmxContentProvider: Querying selection: CURRENCYID=?
V/MmxContentProvider: Querying selection: CURRENCYID=?
V/MmxContentProvider: Rows returned: 1
V/MmxContentProvider: Rows returned: 1
droid-missing: android.database.DatabaseUtils.cursorDoubleToCursorValues()
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Rows returned: 0
V/MmxContentProvider: Rows returned: 0
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Rows returned: 0
V/MmxContentProvider: Rows returned: 0
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Rows returned: 0
V/MmxContentProvider: Rows returned: 0
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/currencyformats
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/currencyformats
V/MmxContentProvider: Querying selection: CURRENCYID=?
V/MmxContentProvider: Querying selection: CURRENCYID=?
V/MmxContentProvider: Rows returned: 1
V/MmxContentProvider: Rows returned: 1
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Rows returned: 0
V/MmxContentProvider: Rows returned: 0
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Rows returned: 0
V/MmxContentProvider: Rows returned: 0
droid: widget com_money_manager_ex_widget_ButtonAddTransactionWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 46 ms
droid: widget com_money_manager_ex_widget_ButtonAddTransactionWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 31 ms
droid: widget com_money_manager_ex_widget_ButtonAddTransactionWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 43 ms
droid: widget com_money_manager_ex_widget_SummaryWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 38 ms
droid: widget com_money_manager_ex_widget_SummaryWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 24 ms
droid: widget com_money_manager_ex_widget_SummaryWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 51 ms
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Rows returned: 0
V/MmxContentProvider: Rows returned: 0
droid: widget com_money_manager_ex_widget_AccountBillsWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 17 ms
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Rows returned: 0
V/MmxContentProvider: Rows returned: 0
droid: widget com_money_manager_ex_widget_AccountBillsWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 29 ms
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying URI: content://com.money.manager.ex.provider/accountbills
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Querying selection: LOWER(STATUS)='open'
V/MmxContentProvider: Rows returned: 0
V/MmxContentProvider: Rows returned: 0
droid: widget com_money_manager_ex_widget_AccountBillsWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 48 ms
droid: widget com_money_manager_ex_widget_SingleAccountWidget-small drawn 510x510 px, 4 place(s) to tap, in 20 ms
droid: widget com_money_manager_ex_widget_SingleAccountWidget-medium drawn 1092x510 px, 4 place(s) to tap, in 22 ms
droid: widget com_money_manager_ex_widget_SingleAccountWidget-large drawn 1092x1146 px, 4 place(s) to tap, in 50 ms
D/ProfileInstaller: Installing profile for com.money.manager.ex
```
