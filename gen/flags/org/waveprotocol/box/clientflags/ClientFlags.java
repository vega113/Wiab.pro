// ===================================================================
//
//   WARNING: GENERATED CODE! DO NOT EDIT!
//
// ===================================================================
//
// This file is generated
//
//   by /src/org/waveprotocol/wave/util/flags/ClientFlagsGenerator.java
// from /client.default.config

package org.waveprotocol.box.clientflags;

/**
 * Contains definitions, getters and initialization code for flags.
 */
public class ClientFlags {

  /**
   * Enumeration for "enableClientDebug" parameter.
   */
  public enum EnableClientDebug {
    ON,
    OFF,
    DEFAULT
  }

  private final String addContactHelpUrl;

  private final String addNotificationEmailsHelpUrl;

  private final String allTemplateLocales;

  private final String allTutorialLocales;

  private final String allWelcomeWaveLocales;

  private final boolean autoprint;

  private final int backgroundPageDelay;

  private final int backgroundPageSize;

  private final boolean clearPendingNotifications;

  private final int clientLoadSearchTimeoutMs;

  private final int closeSuggestionsMenuDelayMs;

  private final boolean configureNotificationSettings;

  private final String csiExperimentIds;

  private final String csiService;

  private final String defaultThreadState;

  private final int digestRemovalCooldownMs;

  private final boolean disableTemplatePrefetch;

  private final int editAccessCheckMs;

  private final int editorInstrumentationBundleSize;

  private final int editorInstrumentationFrequency;

  private final boolean enableAbortOnEmptyBlipMeansCancel;

  private final boolean enableAttachmentDomains;

  private final boolean enableBlipContextMenu;

  private final boolean enableBlipReportAbuse;

  private final boolean enableClientCreatedWelcomeWave;

  private final boolean enableConfigNotificationAnnouncePopup;

  private final boolean enableConsoleLogging;

  private final boolean enableContactsInNavPanel;

  private final boolean enableCopyParticipants;

  private final boolean enableCopyToNewWaveOptions;

  private final boolean enableDebugMenu;

  private final boolean enableDeleteRootBlip;

  private final boolean enableDemoMode;

  private final boolean enableDigestLite;

  private final boolean enableDigestOptimism;

  private final boolean enableEditorDebugging;

  private final boolean enableEditorInstrumentation;

  private final boolean enableEquationEditor;

  private final boolean enableExpandWith;

  private final boolean enableExportButton;

  private final boolean enableExportMenuItem;

  private final boolean enableExportToGoogleDocs;

  private final boolean enableExtensionCache;

  private final boolean enableExtensionsQuicklink;

  private final boolean enableExternalSiteSharing;

  private final boolean enableFakeMode;

  private final boolean enableFolderColors;

  private final boolean enableFullScreenMaximize;

  private final boolean enableFullWaveEditMode;

  private final boolean enableGViewInNewTab;

  private final boolean enableGroupsInNavPanel;

  private final boolean enableHiringMessage;

  private final boolean enableHoverInlineReplies;

  private final boolean enableHtmlTemplates;

  private final boolean enableImageDownsampling;

  private final boolean enableInviteByEmail;

  private final boolean enableInviteByEmailCallout;

  private final boolean enableJsonMessageDebug;

  private final boolean enableLinkToBlip;

  private final boolean enableLinkToHereButton;

  private final boolean enableLinkToWave;

  private final boolean enableNavPanelLogo;

  private final boolean enableNewBlipUi;

  private final boolean enableNewCollapsableThreadUi;

  private final boolean enableNewShinyUi;

  private final boolean enableNextUnreadBlipInFooter;

  private final boolean enableNextUnreadBlipInToolbar;

  private final boolean enableNotificationAnnouncePopup;

  private final boolean enableNotificationPerWave;

  private final boolean enableNotificationSettings;

  private final boolean enableNubifMonkeyPunching;

  private final boolean enableOneWave;

  private final boolean enableOptimisticDigestArchiving;

  private final boolean enableParticipantDiffOnOpen;

  private final boolean enableParticipantRoles;

  private final boolean enablePlaybackRestoration;

  private final boolean enablePrintButton;

  private final boolean enablePrintCtrlP;

  private final boolean enablePrintMenuItem;

  private final boolean enableQuickBlipDelete;

  private final boolean enableRefinement;

  private final boolean enableRegexHooks;

  private final boolean enableRemoveParticipant;

  private final boolean enableReplyBox;

  private final boolean enableRosy;

  private final boolean enableScrolly;

  private final boolean enableSearchDragDrop;

  private final boolean enableSearchPanel;

  private final boolean enableSeenVersioning;

  private final boolean enableSelectionMenu;

  private final boolean enableSimpleDigest;

  private final boolean enableSpellAutocorrect;

  private final boolean enableSpelly;

  private final boolean enableStillUploadingWarning;

  private final boolean enableTemplateLocales;

  private final boolean enableTemplatedSearchPanelNewWave;

  private final boolean enableTemplatedWelcomePanel;

  private final boolean enableThumbnailMenu;

  private final boolean enableToolbarCategories;

  private final boolean enableTopPanel;

  private final boolean enableTrustRequest;

  private final boolean enableTrustyBlacklist;

  private final boolean enableTutorialLocales;

  private final boolean enableTypeToContinue;

  private final boolean enableUndercurrentEditing;

  private final boolean enableUndo;

  private final boolean enableViewportStats;

  private final boolean enableWavePanelHarness;

  private final boolean enableWaveUndo;

  private final boolean enableWaveUndoButtons;

  private final boolean enableWaveUndoUi;

  private final boolean enableWebSocketMode;

  private final boolean enableWebdriverHook;

  private final boolean enableWelcomePanelHooks;

  private final boolean enableWelcomePanelTutorial;

  private final boolean enableWelcomeWaveLocales;

  private final boolean expandWelcomePanelTutorial;

  private final String extensionsAllGroup;

  private final String extensionsFeaturedGroup;

  private final boolean failFastOnUnauthorisedEdits;

  private final String feedbackUrl;

  private final boolean followAllWaves;

  private final boolean forceNewWelcomePanel;

  private final boolean forceShowNotificationAnnouncePopup;

  private final String gviewProviderId;

  private final String gviewUrl;

  private final boolean hideBlueLineReplies;

  private final boolean hideReplyButton;

  private final String hiringMessage;

  private final int idleTimeoutMillis;

  private final boolean ignoreUdwErrors;

  private final boolean inheritAccessRoles;

  private final int initialRpcBackoffMs;

  private final String inviteByMailHelpUrl;

  private final boolean isInternalDogfoodInstance;

  private final int knownIssuesNumber;

  private final int layoutAnimationMs;

  private final String learnMoreAboutNotificationsHelpUrl;

  private final boolean listEmailContacts;

  private final boolean loadOrCreateSettingsWaves;

  private final int logoHeight;

  private final String logoUrl;

  private final int logoWidth;

  private final int maxCalloutParticipants;

  private final int maxContactsDesktop;

  private final int maxContactsMobile;

  private final int maxNumberOfPings;

  private final int maxPrefetchBurstRate;

  private final double maxPrefetchSteadyRate;

  private final int maxRpcBackoffMs;

  private final int maxRpcBurstRate;

  private final double maxRpcSteadyRate;

  private final int minRpcRetryTime;

  private final String mungeDomains;

  private final boolean noIndentedReplies;

  private final String noUdwAuthors;

  private final int numParticipantSuggestions;

  private final int numShortNameContacts;

  private final String pingType;

  private final int playbackPrefetchDelay;

  private final boolean preserveSelectionOnEdit;

  private final String profilePictureGadgetUrl;

  private final int reconnectionFudgeTime;

  private final int refreshContactsDelaySeconds;

  private final int removeParticipantAccessCheckMs;

  private final boolean renderAllRepliesInline;

  private final boolean replaceAllWithPublic;

  private final String robotDomains;

  private final int sanityCheckerTimeoutMs;

  private final boolean schedulerKnobs;

  private final int scrollyFlatSpeed;

  private final int scrollyFlatThreshold;

  private final int scrollyGradient;

  private final boolean scrubReferrers;

  private final boolean searchEmailContacts;

  private final String settingsAvailableLanguages;

  private final boolean showBiDiButtons;

  private final boolean showGadgetSetting;

  private final boolean showLanguageSetting;

  private final boolean showPublicParticipant;

  private final boolean showScrollySetting;

  private final boolean showTrustUrlsSetting;

  private final int slowTaskBucketCutoff;

  private final int slowTaskMinMsCutoff;

  private final int slowTasksReported;

  private final double spellCorrectHighThreshold;

  private final double spellCorrectThreshold;

  private final int spellMenuDelayMs;

  private final int suggestionPollInterval;

  private final int templateLoadTimeoutMs;

  private final String uixImageProxyUrl;

  private final boolean useAttachmentDataDocuments;

  private final boolean useBackendContacts;

  private final boolean useBackgroundWavePaging;

  private final boolean useColoredCarets;

  private final boolean useConversationModel;

  private final boolean useDiffOnOpen;

  private final boolean useExtensionWaves;

  private final boolean useFancyCursorBias;

  private final boolean useFollow;

  private final boolean useHistoryServerForPlayback;

  private final boolean useIdleDetector;

  private final boolean useLineContainer;

  private final boolean useNewBlipStructure;

  private final boolean useNewContactPicker;

  private final boolean useParticipantPanelDragDrop;

  private final boolean useParticipantSuggestion;

  private final boolean usePresentationModel;

  private final boolean usePrivateGadgetStates;

  private final boolean useProfileWaves;

  private final boolean useSemanticCopyPaste;

  private final boolean useWavePaging;

  private final boolean useWebkitCompositionEvents;

  private final boolean useWhitelistInEditor;

  private final boolean validateLocalOps;

  private final int waveCacheTimeToEvict;

  private final int waveFetchTimeout;

  private final boolean waveLoadingIndicator;

  private final double wavePageRatio;

  private final String waveUserDomain;

  private final int waveletSyncIndicatorTimeoutMs;

  private final String welcomePanelTemplateCaptions;

  private final String welcomePanelTemplateIcons;

  private final String welcomePanelTemplateWaves;

  private final String welcomePanelTutorialCaptions;

  private final String welcomePanelTutorialIcons;

  private final String welcomePanelTutorialWaves;

  private final String welcomeWaveId;

  private final double prerenderedUpperScreenNumber;

  private final double prerenderedLowerScreenNumber;

  private final int supplementUpdateDelayMs;

  private final double immediateRenderScrollSpeedPxS;

  private final int afterScrollRenderDelayMs;

  private final String gadgetServerUrl;

  private final String gadgetRelayPath;

  private final String gadgetRpcPath;

  private final int gadgetMetadataLifetimeMs;

  private final EnableClientDebug enableClientDebug;

  /**
   * Debug information for flag values.
   *
   * @return array of pairs (name, value) for each flag.
   *
   * WARNING(danilatos): !! This method leaks our flag names. Ensure it is
   * never called in permutations that can be exposed to the public, so that
   * it gets compiled out in those cases.
   */
  public Object[] getDebugPairs() {
    return new Object[] {
        "addContactHelpUrl", addContactHelpUrl,
        "addNotificationEmailsHelpUrl", addNotificationEmailsHelpUrl,
        "allTemplateLocales", allTemplateLocales,
        "allTutorialLocales", allTutorialLocales,
        "allWelcomeWaveLocales", allWelcomeWaveLocales,
        "autoprint", autoprint,
        "backgroundPageDelay", backgroundPageDelay,
        "backgroundPageSize", backgroundPageSize,
        "clearPendingNotifications", clearPendingNotifications,
        "clientLoadSearchTimeoutMs", clientLoadSearchTimeoutMs,
        "closeSuggestionsMenuDelayMs", closeSuggestionsMenuDelayMs,
        "configureNotificationSettings", configureNotificationSettings,
        "csiExperimentIds", csiExperimentIds,
        "csiService", csiService,
        "defaultThreadState", defaultThreadState,
        "digestRemovalCooldownMs", digestRemovalCooldownMs,
        "disableTemplatePrefetch", disableTemplatePrefetch,
        "editAccessCheckMs", editAccessCheckMs,
        "editorInstrumentationBundleSize", editorInstrumentationBundleSize,
        "editorInstrumentationFrequency", editorInstrumentationFrequency,
        "enableAbortOnEmptyBlipMeansCancel", enableAbortOnEmptyBlipMeansCancel,
        "enableAttachmentDomains", enableAttachmentDomains,
        "enableBlipContextMenu", enableBlipContextMenu,
        "enableBlipReportAbuse", enableBlipReportAbuse,
        "enableClientCreatedWelcomeWave", enableClientCreatedWelcomeWave,
        "enableConfigNotificationAnnouncePopup", enableConfigNotificationAnnouncePopup,
        "enableConsoleLogging", enableConsoleLogging,
        "enableContactsInNavPanel", enableContactsInNavPanel,
        "enableCopyParticipants", enableCopyParticipants,
        "enableCopyToNewWaveOptions", enableCopyToNewWaveOptions,
        "enableDebugMenu", enableDebugMenu,
        "enableDeleteRootBlip", enableDeleteRootBlip,
        "enableDemoMode", enableDemoMode,
        "enableDigestLite", enableDigestLite,
        "enableDigestOptimism", enableDigestOptimism,
        "enableEditorDebugging", enableEditorDebugging,
        "enableEditorInstrumentation", enableEditorInstrumentation,
        "enableEquationEditor", enableEquationEditor,
        "enableExpandWith", enableExpandWith,
        "enableExportButton", enableExportButton,
        "enableExportMenuItem", enableExportMenuItem,
        "enableExportToGoogleDocs", enableExportToGoogleDocs,
        "enableExtensionCache", enableExtensionCache,
        "enableExtensionsQuicklink", enableExtensionsQuicklink,
        "enableExternalSiteSharing", enableExternalSiteSharing,
        "enableFakeMode", enableFakeMode,
        "enableFolderColors", enableFolderColors,
        "enableFullScreenMaximize", enableFullScreenMaximize,
        "enableFullWaveEditMode", enableFullWaveEditMode,
        "enableGViewInNewTab", enableGViewInNewTab,
        "enableGroupsInNavPanel", enableGroupsInNavPanel,
        "enableHiringMessage", enableHiringMessage,
        "enableHoverInlineReplies", enableHoverInlineReplies,
        "enableHtmlTemplates", enableHtmlTemplates,
        "enableImageDownsampling", enableImageDownsampling,
        "enableInviteByEmail", enableInviteByEmail,
        "enableInviteByEmailCallout", enableInviteByEmailCallout,
        "enableJsonMessageDebug", enableJsonMessageDebug,
        "enableLinkToBlip", enableLinkToBlip,
        "enableLinkToHereButton", enableLinkToHereButton,
        "enableLinkToWave", enableLinkToWave,
        "enableNavPanelLogo", enableNavPanelLogo,
        "enableNewBlipUi", enableNewBlipUi,
        "enableNewCollapsableThreadUi", enableNewCollapsableThreadUi,
        "enableNewShinyUi", enableNewShinyUi,
        "enableNextUnreadBlipInFooter", enableNextUnreadBlipInFooter,
        "enableNextUnreadBlipInToolbar", enableNextUnreadBlipInToolbar,
        "enableNotificationAnnouncePopup", enableNotificationAnnouncePopup,
        "enableNotificationPerWave", enableNotificationPerWave,
        "enableNotificationSettings", enableNotificationSettings,
        "enableNubifMonkeyPunching", enableNubifMonkeyPunching,
        "enableOneWave", enableOneWave,
        "enableOptimisticDigestArchiving", enableOptimisticDigestArchiving,
        "enableParticipantDiffOnOpen", enableParticipantDiffOnOpen,
        "enableParticipantRoles", enableParticipantRoles,
        "enablePlaybackRestoration", enablePlaybackRestoration,
        "enablePrintButton", enablePrintButton,
        "enablePrintCtrlP", enablePrintCtrlP,
        "enablePrintMenuItem", enablePrintMenuItem,
        "enableQuickBlipDelete", enableQuickBlipDelete,
        "enableRefinement", enableRefinement,
        "enableRegexHooks", enableRegexHooks,
        "enableRemoveParticipant", enableRemoveParticipant,
        "enableReplyBox", enableReplyBox,
        "enableRosy", enableRosy,
        "enableScrolly", enableScrolly,
        "enableSearchDragDrop", enableSearchDragDrop,
        "enableSearchPanel", enableSearchPanel,
        "enableSeenVersioning", enableSeenVersioning,
        "enableSelectionMenu", enableSelectionMenu,
        "enableSimpleDigest", enableSimpleDigest,
        "enableSpellAutocorrect", enableSpellAutocorrect,
        "enableSpelly", enableSpelly,
        "enableStillUploadingWarning", enableStillUploadingWarning,
        "enableTemplateLocales", enableTemplateLocales,
        "enableTemplatedSearchPanelNewWave", enableTemplatedSearchPanelNewWave,
        "enableTemplatedWelcomePanel", enableTemplatedWelcomePanel,
        "enableThumbnailMenu", enableThumbnailMenu,
        "enableToolbarCategories", enableToolbarCategories,
        "enableTopPanel", enableTopPanel,
        "enableTrustRequest", enableTrustRequest,
        "enableTrustyBlacklist", enableTrustyBlacklist,
        "enableTutorialLocales", enableTutorialLocales,
        "enableTypeToContinue", enableTypeToContinue,
        "enableUndercurrentEditing", enableUndercurrentEditing,
        "enableUndo", enableUndo,
        "enableViewportStats", enableViewportStats,
        "enableWavePanelHarness", enableWavePanelHarness,
        "enableWaveUndo", enableWaveUndo,
        "enableWaveUndoButtons", enableWaveUndoButtons,
        "enableWaveUndoUi", enableWaveUndoUi,
        "enableWebSocketMode", enableWebSocketMode,
        "enableWebdriverHook", enableWebdriverHook,
        "enableWelcomePanelHooks", enableWelcomePanelHooks,
        "enableWelcomePanelTutorial", enableWelcomePanelTutorial,
        "enableWelcomeWaveLocales", enableWelcomeWaveLocales,
        "expandWelcomePanelTutorial", expandWelcomePanelTutorial,
        "extensionsAllGroup", extensionsAllGroup,
        "extensionsFeaturedGroup", extensionsFeaturedGroup,
        "failFastOnUnauthorisedEdits", failFastOnUnauthorisedEdits,
        "feedbackUrl", feedbackUrl,
        "followAllWaves", followAllWaves,
        "forceNewWelcomePanel", forceNewWelcomePanel,
        "forceShowNotificationAnnouncePopup", forceShowNotificationAnnouncePopup,
        "gviewProviderId", gviewProviderId,
        "gviewUrl", gviewUrl,
        "hideBlueLineReplies", hideBlueLineReplies,
        "hideReplyButton", hideReplyButton,
        "hiringMessage", hiringMessage,
        "idleTimeoutMillis", idleTimeoutMillis,
        "ignoreUdwErrors", ignoreUdwErrors,
        "inheritAccessRoles", inheritAccessRoles,
        "initialRpcBackoffMs", initialRpcBackoffMs,
        "inviteByMailHelpUrl", inviteByMailHelpUrl,
        "isInternalDogfoodInstance", isInternalDogfoodInstance,
        "knownIssuesNumber", knownIssuesNumber,
        "layoutAnimationMs", layoutAnimationMs,
        "learnMoreAboutNotificationsHelpUrl", learnMoreAboutNotificationsHelpUrl,
        "listEmailContacts", listEmailContacts,
        "loadOrCreateSettingsWaves", loadOrCreateSettingsWaves,
        "logoHeight", logoHeight,
        "logoUrl", logoUrl,
        "logoWidth", logoWidth,
        "maxCalloutParticipants", maxCalloutParticipants,
        "maxContactsDesktop", maxContactsDesktop,
        "maxContactsMobile", maxContactsMobile,
        "maxNumberOfPings", maxNumberOfPings,
        "maxPrefetchBurstRate", maxPrefetchBurstRate,
        "maxPrefetchSteadyRate", maxPrefetchSteadyRate,
        "maxRpcBackoffMs", maxRpcBackoffMs,
        "maxRpcBurstRate", maxRpcBurstRate,
        "maxRpcSteadyRate", maxRpcSteadyRate,
        "minRpcRetryTime", minRpcRetryTime,
        "mungeDomains", mungeDomains,
        "noIndentedReplies", noIndentedReplies,
        "noUdwAuthors", noUdwAuthors,
        "numParticipantSuggestions", numParticipantSuggestions,
        "numShortNameContacts", numShortNameContacts,
        "pingType", pingType,
        "playbackPrefetchDelay", playbackPrefetchDelay,
        "preserveSelectionOnEdit", preserveSelectionOnEdit,
        "profilePictureGadgetUrl", profilePictureGadgetUrl,
        "reconnectionFudgeTime", reconnectionFudgeTime,
        "refreshContactsDelaySeconds", refreshContactsDelaySeconds,
        "removeParticipantAccessCheckMs", removeParticipantAccessCheckMs,
        "renderAllRepliesInline", renderAllRepliesInline,
        "replaceAllWithPublic", replaceAllWithPublic,
        "robotDomains", robotDomains,
        "sanityCheckerTimeoutMs", sanityCheckerTimeoutMs,
        "schedulerKnobs", schedulerKnobs,
        "scrollyFlatSpeed", scrollyFlatSpeed,
        "scrollyFlatThreshold", scrollyFlatThreshold,
        "scrollyGradient", scrollyGradient,
        "scrubReferrers", scrubReferrers,
        "searchEmailContacts", searchEmailContacts,
        "settingsAvailableLanguages", settingsAvailableLanguages,
        "showBiDiButtons", showBiDiButtons,
        "showGadgetSetting", showGadgetSetting,
        "showLanguageSetting", showLanguageSetting,
        "showPublicParticipant", showPublicParticipant,
        "showScrollySetting", showScrollySetting,
        "showTrustUrlsSetting", showTrustUrlsSetting,
        "slowTaskBucketCutoff", slowTaskBucketCutoff,
        "slowTaskMinMsCutoff", slowTaskMinMsCutoff,
        "slowTasksReported", slowTasksReported,
        "spellCorrectHighThreshold", spellCorrectHighThreshold,
        "spellCorrectThreshold", spellCorrectThreshold,
        "spellMenuDelayMs", spellMenuDelayMs,
        "suggestionPollInterval", suggestionPollInterval,
        "templateLoadTimeoutMs", templateLoadTimeoutMs,
        "uixImageProxyUrl", uixImageProxyUrl,
        "useAttachmentDataDocuments", useAttachmentDataDocuments,
        "useBackendContacts", useBackendContacts,
        "useBackgroundWavePaging", useBackgroundWavePaging,
        "useColoredCarets", useColoredCarets,
        "useConversationModel", useConversationModel,
        "useDiffOnOpen", useDiffOnOpen,
        "useExtensionWaves", useExtensionWaves,
        "useFancyCursorBias", useFancyCursorBias,
        "useFollow", useFollow,
        "useHistoryServerForPlayback", useHistoryServerForPlayback,
        "useIdleDetector", useIdleDetector,
        "useLineContainer", useLineContainer,
        "useNewBlipStructure", useNewBlipStructure,
        "useNewContactPicker", useNewContactPicker,
        "useParticipantPanelDragDrop", useParticipantPanelDragDrop,
        "useParticipantSuggestion", useParticipantSuggestion,
        "usePresentationModel", usePresentationModel,
        "usePrivateGadgetStates", usePrivateGadgetStates,
        "useProfileWaves", useProfileWaves,
        "useSemanticCopyPaste", useSemanticCopyPaste,
        "useWavePaging", useWavePaging,
        "useWebkitCompositionEvents", useWebkitCompositionEvents,
        "useWhitelistInEditor", useWhitelistInEditor,
        "validateLocalOps", validateLocalOps,
        "waveCacheTimeToEvict", waveCacheTimeToEvict,
        "waveFetchTimeout", waveFetchTimeout,
        "waveLoadingIndicator", waveLoadingIndicator,
        "wavePageRatio", wavePageRatio,
        "waveUserDomain", waveUserDomain,
        "waveletSyncIndicatorTimeoutMs", waveletSyncIndicatorTimeoutMs,
        "welcomePanelTemplateCaptions", welcomePanelTemplateCaptions,
        "welcomePanelTemplateIcons", welcomePanelTemplateIcons,
        "welcomePanelTemplateWaves", welcomePanelTemplateWaves,
        "welcomePanelTutorialCaptions", welcomePanelTutorialCaptions,
        "welcomePanelTutorialIcons", welcomePanelTutorialIcons,
        "welcomePanelTutorialWaves", welcomePanelTutorialWaves,
        "welcomeWaveId", welcomeWaveId,
        "prerenderedUpperScreenNumber", prerenderedUpperScreenNumber,
        "prerenderedLowerScreenNumber", prerenderedLowerScreenNumber,
        "supplementUpdateDelayMs", supplementUpdateDelayMs,
        "immediateRenderScrollSpeedPxS", immediateRenderScrollSpeedPxS,
        "afterScrollRenderDelayMs", afterScrollRenderDelayMs,
        "gadgetServerUrl", gadgetServerUrl,
        "gadgetRelayPath", gadgetRelayPath,
        "gadgetRpcPath", gadgetRpcPath,
        "gadgetMetadataLifetimeMs", gadgetMetadataLifetimeMs,
        "enableClientDebug", enableClientDebug,
    };
  }

  /**
   * Constructor which populates fields using ClientFlagsBaseHelper.
   *
   * @param helper helper to get parameter values.
   */
  public ClientFlags(ClientFlagsHelper helper) {
    addContactHelpUrl = helper.getString(FlagConstants.ADD_CONTACT_HELP_URL, "http://www.google.com/support/wave/bin/topic.py?topic=24977");
    addNotificationEmailsHelpUrl = helper.getString(FlagConstants.ADD_NOTIFICATION_EMAILS_HELP_URL, "http://www.google.com/support/wave/bin/answer.py?hl=en&answer=175738");
    allTemplateLocales = helper.getString(FlagConstants.ALL_TEMPLATE_LOCALES, "");
    allTutorialLocales = helper.getString(FlagConstants.ALL_TUTORIAL_LOCALES, "");
    allWelcomeWaveLocales = helper.getString(FlagConstants.ALL_WELCOME_WAVE_LOCALES, "");
    autoprint = helper.getBoolean(FlagConstants.AUTOPRINT, true);
    backgroundPageDelay = helper.getInt(FlagConstants.BACKGROUND_PAGE_DELAY, 150);
    backgroundPageSize = helper.getInt(FlagConstants.BACKGROUND_PAGE_SIZE, 200);
    clearPendingNotifications = helper.getBoolean(FlagConstants.CLEAR_PENDING_NOTIFICATIONS, false);
    clientLoadSearchTimeoutMs = helper.getInt(FlagConstants.CLIENT_LOAD_SEARCH_TIMEOUT_MS, 5000);
    closeSuggestionsMenuDelayMs = helper.getInt(FlagConstants.CLOSE_SUGGESTIONS_MENU_DELAY_MS, 500);
    configureNotificationSettings = helper.getBoolean(FlagConstants.CONFIGURE_NOTIFICATION_SETTINGS, false);
    csiExperimentIds = helper.getString(FlagConstants.CSI_EXPERIMENT_IDS, "");
    csiService = helper.getString(FlagConstants.CSI_SERVICE, "wave_dev");
    defaultThreadState = helper.getString(FlagConstants.DEFAULT_THREAD_STATE, "EXPANDED");
    digestRemovalCooldownMs = helper.getInt(FlagConstants.DIGEST_REMOVAL_COOLDOWN_MS, 5000);
    disableTemplatePrefetch = helper.getBoolean(FlagConstants.DISABLE_TEMPLATE_PREFETCH, false);
    editAccessCheckMs = helper.getInt(FlagConstants.EDIT_ACCESS_CHECK_MS, 20000);
    editorInstrumentationBundleSize = helper.getInt(FlagConstants.EDITOR_INSTRUMENTATION_BUNDLE_SIZE, 20);
    editorInstrumentationFrequency = helper.getInt(FlagConstants.EDITOR_INSTRUMENTATION_FREQUENCY, 5);
    enableAbortOnEmptyBlipMeansCancel = helper.getBoolean(FlagConstants.ENABLE_ABORT_ON_EMPTY_BLIP_MEANS_CANCEL, false);
    enableAttachmentDomains = helper.getBoolean(FlagConstants.ENABLE_ATTACHMENT_DOMAINS, false);
    enableBlipContextMenu = helper.getBoolean(FlagConstants.ENABLE_BLIP_CONTEXT_MENU, false);
    enableBlipReportAbuse = helper.getBoolean(FlagConstants.ENABLE_BLIP_REPORT_ABUSE, false);
    enableClientCreatedWelcomeWave = helper.getBoolean(FlagConstants.ENABLE_CLIENT_CREATED_WELCOME_WAVE, false);
    enableConfigNotificationAnnouncePopup = helper.getBoolean(FlagConstants.ENABLE_CONFIG_NOTIFICATION_ANNOUNCE_POPUP, false);
    enableConsoleLogging = helper.getBoolean(FlagConstants.ENABLE_CONSOLE_LOGGING, false);
    enableContactsInNavPanel = helper.getBoolean(FlagConstants.ENABLE_CONTACTS_IN_NAV_PANEL, false);
    enableCopyParticipants = helper.getBoolean(FlagConstants.ENABLE_COPY_PARTICIPANTS, false);
    enableCopyToNewWaveOptions = helper.getBoolean(FlagConstants.ENABLE_COPY_TO_NEW_WAVE_OPTIONS, false);
    enableDebugMenu = helper.getBoolean(FlagConstants.ENABLE_DEBUG_MENU, false);
    enableDeleteRootBlip = helper.getBoolean(FlagConstants.ENABLE_DELETE_ROOT_BLIP, false);
    enableDemoMode = helper.getBoolean(FlagConstants.ENABLE_DEMO_MODE, false);
    enableDigestLite = helper.getBoolean(FlagConstants.ENABLE_DIGEST_LITE, false);
    enableDigestOptimism = helper.getBoolean(FlagConstants.ENABLE_DIGEST_OPTIMISM, true);
    enableEditorDebugging = helper.getBoolean(FlagConstants.ENABLE_EDITOR_DEBUGGING, false);
    enableEditorInstrumentation = helper.getBoolean(FlagConstants.ENABLE_EDITOR_INSTRUMENTATION, false);
    enableEquationEditor = helper.getBoolean(FlagConstants.ENABLE_EQUATION_EDITOR, false);
    enableExpandWith = helper.getBoolean(FlagConstants.ENABLE_EXPAND_WITH, false);
    enableExportButton = helper.getBoolean(FlagConstants.ENABLE_EXPORT_BUTTON, false);
    enableExportMenuItem = helper.getBoolean(FlagConstants.ENABLE_EXPORT_MENU_ITEM, false);
    enableExportToGoogleDocs = helper.getBoolean(FlagConstants.ENABLE_EXPORT_TO_GOOGLE_DOCS, false);
    enableExtensionCache = helper.getBoolean(FlagConstants.ENABLE_EXTENSION_CACHE, true);
    enableExtensionsQuicklink = helper.getBoolean(FlagConstants.ENABLE_EXTENSIONS_QUICKLINK, true);
    enableExternalSiteSharing = helper.getBoolean(FlagConstants.ENABLE_EXTERNAL_SITE_SHARING, false);
    enableFakeMode = helper.getBoolean(FlagConstants.ENABLE_FAKE_MODE, false);
    enableFolderColors = helper.getBoolean(FlagConstants.ENABLE_FOLDER_COLORS, false);
    enableFullScreenMaximize = helper.getBoolean(FlagConstants.ENABLE_FULL_SCREEN_MAXIMIZE, false);
    enableFullWaveEditMode = helper.getBoolean(FlagConstants.ENABLE_FULL_WAVE_EDIT_MODE, false);
    enableGViewInNewTab = helper.getBoolean(FlagConstants.ENABLE_G_VIEW_IN_NEW_TAB, false);
    enableGroupsInNavPanel = helper.getBoolean(FlagConstants.ENABLE_GROUPS_IN_NAV_PANEL, false);
    enableHiringMessage = helper.getBoolean(FlagConstants.ENABLE_HIRING_MESSAGE, false);
    enableHoverInlineReplies = helper.getBoolean(FlagConstants.ENABLE_HOVER_INLINE_REPLIES, false);
    enableHtmlTemplates = helper.getBoolean(FlagConstants.ENABLE_HTML_TEMPLATES, false);
    enableImageDownsampling = helper.getBoolean(FlagConstants.ENABLE_IMAGE_DOWNSAMPLING, true);
    enableInviteByEmail = helper.getBoolean(FlagConstants.ENABLE_INVITE_BY_EMAIL, false);
    enableInviteByEmailCallout = helper.getBoolean(FlagConstants.ENABLE_INVITE_BY_EMAIL_CALLOUT, true);
    enableJsonMessageDebug = helper.getBoolean(FlagConstants.ENABLE_JSON_MESSAGE_DEBUG, false);
    enableLinkToBlip = helper.getBoolean(FlagConstants.ENABLE_LINK_TO_BLIP, false);
    enableLinkToHereButton = helper.getBoolean(FlagConstants.ENABLE_LINK_TO_HERE_BUTTON, false);
    enableLinkToWave = helper.getBoolean(FlagConstants.ENABLE_LINK_TO_WAVE, false);
    enableNavPanelLogo = helper.getBoolean(FlagConstants.ENABLE_NAV_PANEL_LOGO, false);
    enableNewBlipUi = helper.getBoolean(FlagConstants.ENABLE_NEW_BLIP_UI, false);
    enableNewCollapsableThreadUi = helper.getBoolean(FlagConstants.ENABLE_NEW_COLLAPSABLE_THREAD_UI, false);
    enableNewShinyUi = helper.getBoolean(FlagConstants.ENABLE_NEW_SHINY_UI, false);
    enableNextUnreadBlipInFooter = helper.getBoolean(FlagConstants.ENABLE_NEXT_UNREAD_BLIP_IN_FOOTER, false);
    enableNextUnreadBlipInToolbar = helper.getBoolean(FlagConstants.ENABLE_NEXT_UNREAD_BLIP_IN_TOOLBAR, false);
    enableNotificationAnnouncePopup = helper.getBoolean(FlagConstants.ENABLE_NOTIFICATION_ANNOUNCE_POPUP, false);
    enableNotificationPerWave = helper.getBoolean(FlagConstants.ENABLE_NOTIFICATION_PER_WAVE, false);
    enableNotificationSettings = helper.getBoolean(FlagConstants.ENABLE_NOTIFICATION_SETTINGS, false);
    enableNubifMonkeyPunching = helper.getBoolean(FlagConstants.ENABLE_NUBIF_MONKEY_PUNCHING, false);
    enableOneWave = helper.getBoolean(FlagConstants.ENABLE_ONE_WAVE, false);
    enableOptimisticDigestArchiving = helper.getBoolean(FlagConstants.ENABLE_OPTIMISTIC_DIGEST_ARCHIVING, false);
    enableParticipantDiffOnOpen = helper.getBoolean(FlagConstants.ENABLE_PARTICIPANT_DIFF_ON_OPEN, true);
    enableParticipantRoles = helper.getBoolean(FlagConstants.ENABLE_PARTICIPANT_ROLES, false);
    enablePlaybackRestoration = helper.getBoolean(FlagConstants.ENABLE_PLAYBACK_RESTORATION, false);
    enablePrintButton = helper.getBoolean(FlagConstants.ENABLE_PRINT_BUTTON, false);
    enablePrintCtrlP = helper.getBoolean(FlagConstants.ENABLE_PRINT_CTRL_P, false);
    enablePrintMenuItem = helper.getBoolean(FlagConstants.ENABLE_PRINT_MENU_ITEM, false);
    enableQuickBlipDelete = helper.getBoolean(FlagConstants.ENABLE_QUICK_BLIP_DELETE, false);
    enableRefinement = helper.getBoolean(FlagConstants.ENABLE_REFINEMENT, false);
    enableRegexHooks = helper.getBoolean(FlagConstants.ENABLE_REGEX_HOOKS, true);
    enableRemoveParticipant = helper.getBoolean(FlagConstants.ENABLE_REMOVE_PARTICIPANT, true);
    enableReplyBox = helper.getBoolean(FlagConstants.ENABLE_REPLY_BOX, false);
    enableRosy = helper.getBoolean(FlagConstants.ENABLE_ROSY, false);
    enableScrolly = helper.getBoolean(FlagConstants.ENABLE_SCROLLY, true);
    enableSearchDragDrop = helper.getBoolean(FlagConstants.ENABLE_SEARCH_DRAG_DROP, true);
    enableSearchPanel = helper.getBoolean(FlagConstants.ENABLE_SEARCH_PANEL, false);
    enableSeenVersioning = helper.getBoolean(FlagConstants.ENABLE_SEEN_VERSIONING, true);
    enableSelectionMenu = helper.getBoolean(FlagConstants.ENABLE_SELECTION_MENU, false);
    enableSimpleDigest = helper.getBoolean(FlagConstants.ENABLE_SIMPLE_DIGEST, false);
    enableSpellAutocorrect = helper.getBoolean(FlagConstants.ENABLE_SPELL_AUTOCORRECT, false);
    enableSpelly = helper.getBoolean(FlagConstants.ENABLE_SPELLY, true);
    enableStillUploadingWarning = helper.getBoolean(FlagConstants.ENABLE_STILL_UPLOADING_WARNING, true);
    enableTemplateLocales = helper.getBoolean(FlagConstants.ENABLE_TEMPLATE_LOCALES, false);
    enableTemplatedSearchPanelNewWave = helper.getBoolean(FlagConstants.ENABLE_TEMPLATED_SEARCH_PANEL_NEW_WAVE, false);
    enableTemplatedWelcomePanel = helper.getBoolean(FlagConstants.ENABLE_TEMPLATED_WELCOME_PANEL, false);
    enableThumbnailMenu = helper.getBoolean(FlagConstants.ENABLE_THUMBNAIL_MENU, false);
    enableToolbarCategories = helper.getBoolean(FlagConstants.ENABLE_TOOLBAR_CATEGORIES, false);
    enableTopPanel = helper.getBoolean(FlagConstants.ENABLE_TOP_PANEL, true);
    enableTrustRequest = helper.getBoolean(FlagConstants.ENABLE_TRUST_REQUEST, false);
    enableTrustyBlacklist = helper.getBoolean(FlagConstants.ENABLE_TRUSTY_BLACKLIST, false);
    enableTutorialLocales = helper.getBoolean(FlagConstants.ENABLE_TUTORIAL_LOCALES, false);
    enableTypeToContinue = helper.getBoolean(FlagConstants.ENABLE_TYPE_TO_CONTINUE, false);
    enableUndercurrentEditing = helper.getBoolean(FlagConstants.ENABLE_UNDERCURRENT_EDITING, true);
    enableUndo = helper.getBoolean(FlagConstants.ENABLE_UNDO, true);
    enableViewportStats = helper.getBoolean(FlagConstants.ENABLE_VIEWPORT_STATS, false);
    enableWavePanelHarness = helper.getBoolean(FlagConstants.ENABLE_WAVE_PANEL_HARNESS, true);
    enableWaveUndo = helper.getBoolean(FlagConstants.ENABLE_WAVE_UNDO, false);
    enableWaveUndoButtons = helper.getBoolean(FlagConstants.ENABLE_WAVE_UNDO_BUTTONS, false);
    enableWaveUndoUi = helper.getBoolean(FlagConstants.ENABLE_WAVE_UNDO_UI, false);
    enableWebSocketMode = helper.getBoolean(FlagConstants.ENABLE_WEB_SOCKET_MODE, false);
    enableWebdriverHook = helper.getBoolean(FlagConstants.ENABLE_WEBDRIVER_HOOK, false);
    enableWelcomePanelHooks = helper.getBoolean(FlagConstants.ENABLE_WELCOME_PANEL_HOOKS, false);
    enableWelcomePanelTutorial = helper.getBoolean(FlagConstants.ENABLE_WELCOME_PANEL_TUTORIAL, false);
    enableWelcomeWaveLocales = helper.getBoolean(FlagConstants.ENABLE_WELCOME_WAVE_LOCALES, false);
    expandWelcomePanelTutorial = helper.getBoolean(FlagConstants.EXPAND_WELCOME_PANEL_TUTORIAL, false);
    extensionsAllGroup = helper.getString(FlagConstants.EXTENSIONS_ALL_GROUP, "");
    extensionsFeaturedGroup = helper.getString(FlagConstants.EXTENSIONS_FEATURED_GROUP, "");
    failFastOnUnauthorisedEdits = helper.getBoolean(FlagConstants.FAIL_FAST_ON_UNAUTHORISED_EDITS, false);
    feedbackUrl = helper.getString(FlagConstants.FEEDBACK_URL, "");
    followAllWaves = helper.getBoolean(FlagConstants.FOLLOW_ALL_WAVES, true);
    forceNewWelcomePanel = helper.getBoolean(FlagConstants.FORCE_NEW_WELCOME_PANEL, false);
    forceShowNotificationAnnouncePopup = helper.getBoolean(FlagConstants.FORCE_SHOW_NOTIFICATION_ANNOUNCE_POPUP, false);
    gviewProviderId = helper.getString(FlagConstants.GVIEW_PROVIDER_ID, "");
    gviewUrl = helper.getString(FlagConstants.GVIEW_URL, "");
    hideBlueLineReplies = helper.getBoolean(FlagConstants.HIDE_BLUE_LINE_REPLIES, false);
    hideReplyButton = helper.getBoolean(FlagConstants.HIDE_REPLY_BUTTON, false);
    hiringMessage = helper.getString(FlagConstants.HIRING_MESSAGE, "Wave team is _hiring_!");
    idleTimeoutMillis = helper.getInt(FlagConstants.IDLE_TIMEOUT_MILLIS, 300000);
    ignoreUdwErrors = helper.getBoolean(FlagConstants.IGNORE_UDW_ERRORS, true);
    inheritAccessRoles = helper.getBoolean(FlagConstants.INHERIT_ACCESS_ROLES, true);
    initialRpcBackoffMs = helper.getInt(FlagConstants.INITIAL_RPC_BACKOFF_MS, 1000);
    inviteByMailHelpUrl = helper.getString(FlagConstants.INVITE_BY_MAIL_HELP_URL, "http://www.google.com/support/wave/bin/answer.py?answer=182709");
    isInternalDogfoodInstance = helper.getBoolean(FlagConstants.IS_INTERNAL_DOGFOOD_INSTANCE, false);
    knownIssuesNumber = helper.getInt(FlagConstants.KNOWN_ISSUES_NUMBER, -1);
    layoutAnimationMs = helper.getInt(FlagConstants.LAYOUT_ANIMATION_MS, 300);
    learnMoreAboutNotificationsHelpUrl = helper.getString(FlagConstants.LEARN_MORE_ABOUT_NOTIFICATIONS_HELP_URL, "http://www.google.com/support/wave/bin/answer.py?hl=en&answer=175737");
    listEmailContacts = helper.getBoolean(FlagConstants.LIST_EMAIL_CONTACTS, true);
    loadOrCreateSettingsWaves = helper.getBoolean(FlagConstants.LOAD_OR_CREATE_SETTINGS_WAVES, false);
    logoHeight = helper.getInt(FlagConstants.LOGO_HEIGHT, 39);
    logoUrl = helper.getString(FlagConstants.LOGO_URL, "static/images/logo.png");
    logoWidth = helper.getInt(FlagConstants.LOGO_WIDTH, 136);
    maxCalloutParticipants = helper.getInt(FlagConstants.MAX_CALLOUT_PARTICIPANTS, 3);
    maxContactsDesktop = helper.getInt(FlagConstants.MAX_CONTACTS_DESKTOP, 50);
    maxContactsMobile = helper.getInt(FlagConstants.MAX_CONTACTS_MOBILE, 30);
    maxNumberOfPings = helper.getInt(FlagConstants.MAX_NUMBER_OF_PINGS, 10);
    maxPrefetchBurstRate = helper.getInt(FlagConstants.MAX_PREFETCH_BURST_RATE, 40);
    maxPrefetchSteadyRate = helper.getDouble(FlagConstants.MAX_PREFETCH_STEADY_RATE, 0.5);
    maxRpcBackoffMs = helper.getInt(FlagConstants.MAX_RPC_BACKOFF_MS, 60000);
    maxRpcBurstRate = helper.getInt(FlagConstants.MAX_RPC_BURST_RATE, 10);
    maxRpcSteadyRate = helper.getDouble(FlagConstants.MAX_RPC_STEADY_RATE, 1.0);
    minRpcRetryTime = helper.getInt(FlagConstants.MIN_RPC_RETRY_TIME, 5000);
    mungeDomains = helper.getString(FlagConstants.MUNGE_DOMAINS, "gmail.com googlemail.com");
    noIndentedReplies = helper.getBoolean(FlagConstants.NO_INDENTED_REPLIES, false);
    noUdwAuthors = helper.getString(FlagConstants.NO_UDW_AUTHORS, "");
    numParticipantSuggestions = helper.getInt(FlagConstants.NUM_PARTICIPANT_SUGGESTIONS, 5);
    numShortNameContacts = helper.getInt(FlagConstants.NUM_SHORT_NAME_CONTACTS, 50);
    pingType = helper.getString(FlagConstants.PING_TYPE, "DISABLED");
    playbackPrefetchDelay = helper.getInt(FlagConstants.PLAYBACK_PREFETCH_DELAY, 1000);
    preserveSelectionOnEdit = helper.getBoolean(FlagConstants.PRESERVE_SELECTION_ON_EDIT, false);
    profilePictureGadgetUrl = helper.getString(FlagConstants.PROFILE_PICTURE_GADGET_URL, "https://wave.google.com/wave/static/gadgets/onepick.xml");
    reconnectionFudgeTime = helper.getInt(FlagConstants.RECONNECTION_FUDGE_TIME, 10000);
    refreshContactsDelaySeconds = helper.getInt(FlagConstants.REFRESH_CONTACTS_DELAY_SECONDS, 30);
    removeParticipantAccessCheckMs = helper.getInt(FlagConstants.REMOVE_PARTICIPANT_ACCESS_CHECK_MS, 10000);
    renderAllRepliesInline = helper.getBoolean(FlagConstants.RENDER_ALL_REPLIES_INLINE, false);
    replaceAllWithPublic = helper.getBoolean(FlagConstants.REPLACE_ALL_WITH_PUBLIC, false);
    robotDomains = helper.getString(FlagConstants.ROBOT_DOMAINS, "");
    sanityCheckerTimeoutMs = helper.getInt(FlagConstants.SANITY_CHECKER_TIMEOUT_MS, 60000);
    schedulerKnobs = helper.getBoolean(FlagConstants.SCHEDULER_KNOBS, false);
    scrollyFlatSpeed = helper.getInt(FlagConstants.SCROLLY_FLAT_SPEED, 300);
    scrollyFlatThreshold = helper.getInt(FlagConstants.SCROLLY_FLAT_THRESHOLD, 25);
    scrollyGradient = helper.getInt(FlagConstants.SCROLLY_GRADIENT, 5);
    scrubReferrers = helper.getBoolean(FlagConstants.SCRUB_REFERRERS, true);
    searchEmailContacts = helper.getBoolean(FlagConstants.SEARCH_EMAIL_CONTACTS, true);
    settingsAvailableLanguages = helper.getString(FlagConstants.SETTINGS_AVAILABLE_LANGUAGES, "ar bg ca cs da de el en en_GB es fi fil fr hi hr hu id it iw ja ko lt lv nl no pl pt pt_PT ro ru sk sl sr sv th tr uk vi zh zh_TW");
    showBiDiButtons = helper.getBoolean(FlagConstants.SHOW_BI_DI_BUTTONS, false);
    showGadgetSetting = helper.getBoolean(FlagConstants.SHOW_GADGET_SETTING, false);
    showLanguageSetting = helper.getBoolean(FlagConstants.SHOW_LANGUAGE_SETTING, false);
    showPublicParticipant = helper.getBoolean(FlagConstants.SHOW_PUBLIC_PARTICIPANT, true);
    showScrollySetting = helper.getBoolean(FlagConstants.SHOW_SCROLLY_SETTING, false);
    showTrustUrlsSetting = helper.getBoolean(FlagConstants.SHOW_TRUST_URLS_SETTING, false);
    slowTaskBucketCutoff = helper.getInt(FlagConstants.SLOW_TASK_BUCKET_CUTOFF, 3);
    slowTaskMinMsCutoff = helper.getInt(FlagConstants.SLOW_TASK_MIN_MS_CUTOFF, 100);
    slowTasksReported = helper.getInt(FlagConstants.SLOW_TASKS_REPORTED, 10);
    spellCorrectHighThreshold = helper.getDouble(FlagConstants.SPELL_CORRECT_HIGH_THRESHOLD, 0.0);
    spellCorrectThreshold = helper.getDouble(FlagConstants.SPELL_CORRECT_THRESHOLD, 1.0);
    spellMenuDelayMs = helper.getInt(FlagConstants.SPELL_MENU_DELAY_MS, 100);
    suggestionPollInterval = helper.getInt(FlagConstants.SUGGESTION_POLL_INTERVAL, 10000);
    templateLoadTimeoutMs = helper.getInt(FlagConstants.TEMPLATE_LOAD_TIMEOUT_MS, 10000);
    uixImageProxyUrl = helper.getString(FlagConstants.UIX_IMAGE_PROXY_URL, "http://opensocial-prod.corp.googleusercontent.com/gadgets/proxy");
    useAttachmentDataDocuments = helper.getBoolean(FlagConstants.USE_ATTACHMENT_DATA_DOCUMENTS, true);
    useBackendContacts = helper.getBoolean(FlagConstants.USE_BACKEND_CONTACTS, false);
    useBackgroundWavePaging = helper.getBoolean(FlagConstants.USE_BACKGROUND_WAVE_PAGING, false);
    useColoredCarets = helper.getBoolean(FlagConstants.USE_COLORED_CARETS, true);
    useConversationModel = helper.getBoolean(FlagConstants.USE_CONVERSATION_MODEL, false);
    useDiffOnOpen = helper.getBoolean(FlagConstants.USE_DIFF_ON_OPEN, true);
    useExtensionWaves = helper.getBoolean(FlagConstants.USE_EXTENSION_WAVES, true);
    useFancyCursorBias = helper.getBoolean(FlagConstants.USE_FANCY_CURSOR_BIAS, false);
    useFollow = helper.getBoolean(FlagConstants.USE_FOLLOW, false);
    useHistoryServerForPlayback = helper.getBoolean(FlagConstants.USE_HISTORY_SERVER_FOR_PLAYBACK, true);
    useIdleDetector = helper.getBoolean(FlagConstants.USE_IDLE_DETECTOR, false);
    useLineContainer = helper.getBoolean(FlagConstants.USE_LINE_CONTAINER, true);
    useNewBlipStructure = helper.getBoolean(FlagConstants.USE_NEW_BLIP_STRUCTURE, true);
    useNewContactPicker = helper.getBoolean(FlagConstants.USE_NEW_CONTACT_PICKER, false);
    useParticipantPanelDragDrop = helper.getBoolean(FlagConstants.USE_PARTICIPANT_PANEL_DRAG_DROP, false);
    useParticipantSuggestion = helper.getBoolean(FlagConstants.USE_PARTICIPANT_SUGGESTION, false);
    usePresentationModel = helper.getBoolean(FlagConstants.USE_PRESENTATION_MODEL, false);
    usePrivateGadgetStates = helper.getBoolean(FlagConstants.USE_PRIVATE_GADGET_STATES, true);
    useProfileWaves = helper.getBoolean(FlagConstants.USE_PROFILE_WAVES, true);
    useSemanticCopyPaste = helper.getBoolean(FlagConstants.USE_SEMANTIC_COPY_PASTE, true);
    useWavePaging = helper.getBoolean(FlagConstants.USE_WAVE_PAGING, false);
    useWebkitCompositionEvents = helper.getBoolean(FlagConstants.USE_WEBKIT_COMPOSITION_EVENTS, true);
    useWhitelistInEditor = helper.getBoolean(FlagConstants.USE_WHITELIST_IN_EDITOR, false);
    validateLocalOps = helper.getBoolean(FlagConstants.VALIDATE_LOCAL_OPS, true);
    waveCacheTimeToEvict = helper.getInt(FlagConstants.WAVE_CACHE_TIME_TO_EVICT, 60000);
    waveFetchTimeout = helper.getInt(FlagConstants.WAVE_FETCH_TIMEOUT, 15000);
    waveLoadingIndicator = helper.getBoolean(FlagConstants.WAVE_LOADING_INDICATOR, false);
    wavePageRatio = helper.getDouble(FlagConstants.WAVE_PAGE_RATIO, 1.2);
    waveUserDomain = helper.getString(FlagConstants.WAVE_USER_DOMAIN, "googlewave.com");
    waveletSyncIndicatorTimeoutMs = helper.getInt(FlagConstants.WAVELET_SYNC_INDICATOR_TIMEOUT_MS, 12000);
    welcomePanelTemplateCaptions = helper.getString(FlagConstants.WELCOME_PANEL_TEMPLATE_CAPTIONS, "");
    welcomePanelTemplateIcons = helper.getString(FlagConstants.WELCOME_PANEL_TEMPLATE_ICONS, "");
    welcomePanelTemplateWaves = helper.getString(FlagConstants.WELCOME_PANEL_TEMPLATE_WAVES, "");
    welcomePanelTutorialCaptions = helper.getString(FlagConstants.WELCOME_PANEL_TUTORIAL_CAPTIONS, "");
    welcomePanelTutorialIcons = helper.getString(FlagConstants.WELCOME_PANEL_TUTORIAL_ICONS, "");
    welcomePanelTutorialWaves = helper.getString(FlagConstants.WELCOME_PANEL_TUTORIAL_WAVES, "");
    welcomeWaveId = helper.getString(FlagConstants.WELCOME_WAVE_ID, "");
    prerenderedUpperScreenNumber = helper.getDouble(FlagConstants.PRERENDERED_UPPER_SCREEN_NUMBER, 1.0);
    prerenderedLowerScreenNumber = helper.getDouble(FlagConstants.PRERENDERED_LOWER_SCREEN_NUMBER, 1.0);
    supplementUpdateDelayMs = helper.getInt(FlagConstants.SUPPLEMENT_UPDATE_DELAY_MS, 5000);
    immediateRenderScrollSpeedPxS = helper.getDouble(FlagConstants.IMMEDIATE_RENDER_SCROLL_SPEED_PX_S, 100.0);
    afterScrollRenderDelayMs = helper.getInt(FlagConstants.AFTER_SCROLL_RENDER_DELAY_MS, 100);
    gadgetServerUrl = helper.getString(FlagConstants.GADGET_SERVER_URL, "");
    gadgetRelayPath = helper.getString(FlagConstants.GADGET_RELAY_PATH, "gadgets/files/container/rpc_relay.html");
    gadgetRpcPath = helper.getString(FlagConstants.GADGET_RPC_PATH, "/gadgets/js/core:rpc.js");
    gadgetMetadataLifetimeMs = helper.getInt(FlagConstants.GADGET_METADATA_LIFETIME_MS, 3600000);
    enableClientDebug = EnableClientDebug.valueOf(helper.getString(FlagConstants.ENABLE_CLIENT_DEBUG, "default").toUpperCase());
  }

  /**
   * @return addContactHelpUrl
   */
  public String addContactHelpUrl() {
    return addContactHelpUrl;
  }

  /**
   * @return addNotificationEmailsHelpUrl
   */
  public String addNotificationEmailsHelpUrl() {
    return addNotificationEmailsHelpUrl;
  }

  /**
   * @return allTemplateLocales
   */
  public String allTemplateLocales() {
    return allTemplateLocales;
  }

  /**
   * @return allTutorialLocales
   */
  public String allTutorialLocales() {
    return allTutorialLocales;
  }

  /**
   * @return allWelcomeWaveLocales
   */
  public String allWelcomeWaveLocales() {
    return allWelcomeWaveLocales;
  }

  /**
   * @return autoprint
   */
  public boolean autoprint() {
    return autoprint;
  }

  /**
   * @return backgroundPageDelay
   */
  public int backgroundPageDelay() {
    return backgroundPageDelay;
  }

  /**
   * @return backgroundPageSize
   */
  public int backgroundPageSize() {
    return backgroundPageSize;
  }

  /**
   * @return clearPendingNotifications
   */
  public boolean clearPendingNotifications() {
    return clearPendingNotifications;
  }

  /**
   * @return clientLoadSearchTimeoutMs
   */
  public int clientLoadSearchTimeoutMs() {
    return clientLoadSearchTimeoutMs;
  }

  /**
   * @return closeSuggestionsMenuDelayMs
   */
  public int closeSuggestionsMenuDelayMs() {
    return closeSuggestionsMenuDelayMs;
  }

  /**
   * @return configureNotificationSettings
   */
  public boolean configureNotificationSettings() {
    return configureNotificationSettings;
  }

  /**
   * @return csiExperimentIds
   */
  public String csiExperimentIds() {
    return csiExperimentIds;
  }

  /**
   * @return csiService
   */
  public String csiService() {
    return csiService;
  }

  /**
   * @return defaultThreadState
   */
  public String defaultThreadState() {
    return defaultThreadState;
  }

  /**
   * @return digestRemovalCooldownMs
   */
  public int digestRemovalCooldownMs() {
    return digestRemovalCooldownMs;
  }

  /**
   * @return disableTemplatePrefetch
   */
  public boolean disableTemplatePrefetch() {
    return disableTemplatePrefetch;
  }

  /**
   * @return editAccessCheckMs
   */
  public int editAccessCheckMs() {
    return editAccessCheckMs;
  }

  /**
   * @return editorInstrumentationBundleSize
   */
  public int editorInstrumentationBundleSize() {
    return editorInstrumentationBundleSize;
  }

  /**
   * @return editorInstrumentationFrequency
   */
  public int editorInstrumentationFrequency() {
    return editorInstrumentationFrequency;
  }

  /**
   * @return enableAbortOnEmptyBlipMeansCancel
   */
  public boolean enableAbortOnEmptyBlipMeansCancel() {
    return enableAbortOnEmptyBlipMeansCancel;
  }

  /**
   * @return enableAttachmentDomains
   */
  public boolean enableAttachmentDomains() {
    return enableAttachmentDomains;
  }

  /**
   * @return enableBlipContextMenu
   */
  public boolean enableBlipContextMenu() {
    return enableBlipContextMenu;
  }

  /**
   * @return enableBlipReportAbuse
   */
  public boolean enableBlipReportAbuse() {
    return enableBlipReportAbuse;
  }

  /**
   * @return enableClientCreatedWelcomeWave
   */
  public boolean enableClientCreatedWelcomeWave() {
    return enableClientCreatedWelcomeWave;
  }

  /**
   * @return enableConfigNotificationAnnouncePopup
   */
  public boolean enableConfigNotificationAnnouncePopup() {
    return enableConfigNotificationAnnouncePopup;
  }

  /**
   * @return enableConsoleLogging
   */
  public boolean enableConsoleLogging() {
    return enableConsoleLogging;
  }

  /**
   * @return enableContactsInNavPanel
   */
  public boolean enableContactsInNavPanel() {
    return enableContactsInNavPanel;
  }

  /**
   * @return enableCopyParticipants
   */
  public boolean enableCopyParticipants() {
    return enableCopyParticipants;
  }

  /**
   * @return enableCopyToNewWaveOptions
   */
  public boolean enableCopyToNewWaveOptions() {
    return enableCopyToNewWaveOptions;
  }

  /**
   * @return enableDebugMenu
   */
  public boolean enableDebugMenu() {
    return enableDebugMenu;
  }

  /**
   * @return enableDeleteRootBlip
   */
  public boolean enableDeleteRootBlip() {
    return enableDeleteRootBlip;
  }

  /**
   * @return enableDemoMode
   */
  public boolean enableDemoMode() {
    return enableDemoMode;
  }

  /**
   * @return enableDigestLite
   */
  public boolean enableDigestLite() {
    return enableDigestLite;
  }

  /**
   * @return enableDigestOptimism
   */
  public boolean enableDigestOptimism() {
    return enableDigestOptimism;
  }

  /**
   * @return enableEditorDebugging
   */
  public boolean enableEditorDebugging() {
    return enableEditorDebugging;
  }

  /**
   * @return enableEditorInstrumentation
   */
  public boolean enableEditorInstrumentation() {
    return enableEditorInstrumentation;
  }

  /**
   * @return enableEquationEditor
   */
  public boolean enableEquationEditor() {
    return enableEquationEditor;
  }

  /**
   * @return enableExpandWith
   */
  public boolean enableExpandWith() {
    return enableExpandWith;
  }

  /**
   * @return enableExportButton
   */
  public boolean enableExportButton() {
    return enableExportButton;
  }

  /**
   * @return enableExportMenuItem
   */
  public boolean enableExportMenuItem() {
    return enableExportMenuItem;
  }

  /**
   * @return enableExportToGoogleDocs
   */
  public boolean enableExportToGoogleDocs() {
    return enableExportToGoogleDocs;
  }

  /**
   * @return enableExtensionCache
   */
  public boolean enableExtensionCache() {
    return enableExtensionCache;
  }

  /**
   * @return enableExtensionsQuicklink
   */
  public boolean enableExtensionsQuicklink() {
    return enableExtensionsQuicklink;
  }

  /**
   * @return enableExternalSiteSharing
   */
  public boolean enableExternalSiteSharing() {
    return enableExternalSiteSharing;
  }

  /**
   * @return enableFakeMode
   */
  public boolean enableFakeMode() {
    return enableFakeMode;
  }

  /**
   * @return enableFolderColors
   */
  public boolean enableFolderColors() {
    return enableFolderColors;
  }

  /**
   * @return enableFullScreenMaximize
   */
  public boolean enableFullScreenMaximize() {
    return enableFullScreenMaximize;
  }

  /**
   * @return enableFullWaveEditMode
   */
  public boolean enableFullWaveEditMode() {
    return enableFullWaveEditMode;
  }

  /**
   * @return enableGViewInNewTab
   */
  public boolean enableGViewInNewTab() {
    return enableGViewInNewTab;
  }

  /**
   * @return enableGroupsInNavPanel
   */
  public boolean enableGroupsInNavPanel() {
    return enableGroupsInNavPanel;
  }

  /**
   * @return enableHiringMessage
   */
  public boolean enableHiringMessage() {
    return enableHiringMessage;
  }

  /**
   * @return enableHoverInlineReplies
   */
  public boolean enableHoverInlineReplies() {
    return enableHoverInlineReplies;
  }

  /**
   * @return enableHtmlTemplates
   */
  public boolean enableHtmlTemplates() {
    return enableHtmlTemplates;
  }

  /**
   * @return enableImageDownsampling
   */
  public boolean enableImageDownsampling() {
    return enableImageDownsampling;
  }

  /**
   * @return enableInviteByEmail
   */
  public boolean enableInviteByEmail() {
    return enableInviteByEmail;
  }

  /**
   * @return enableInviteByEmailCallout
   */
  public boolean enableInviteByEmailCallout() {
    return enableInviteByEmailCallout;
  }

  /**
   * @return enableJsonMessageDebug
   */
  public boolean enableJsonMessageDebug() {
    return enableJsonMessageDebug;
  }

  /**
   * @return enableLinkToBlip
   */
  public boolean enableLinkToBlip() {
    return enableLinkToBlip;
  }

  /**
   * @return enableLinkToHereButton
   */
  public boolean enableLinkToHereButton() {
    return enableLinkToHereButton;
  }

  /**
   * @return enableLinkToWave
   */
  public boolean enableLinkToWave() {
    return enableLinkToWave;
  }

  /**
   * @return enableNavPanelLogo
   */
  public boolean enableNavPanelLogo() {
    return enableNavPanelLogo;
  }

  /**
   * @return enableNewBlipUi
   */
  public boolean enableNewBlipUi() {
    return enableNewBlipUi;
  }

  /**
   * @return enableNewCollapsableThreadUi
   */
  public boolean enableNewCollapsableThreadUi() {
    return enableNewCollapsableThreadUi;
  }

  /**
   * @return enableNewShinyUi
   */
  public boolean enableNewShinyUi() {
    return enableNewShinyUi;
  }

  /**
   * @return enableNextUnreadBlipInFooter
   */
  public boolean enableNextUnreadBlipInFooter() {
    return enableNextUnreadBlipInFooter;
  }

  /**
   * @return enableNextUnreadBlipInToolbar
   */
  public boolean enableNextUnreadBlipInToolbar() {
    return enableNextUnreadBlipInToolbar;
  }

  /**
   * @return enableNotificationAnnouncePopup
   */
  public boolean enableNotificationAnnouncePopup() {
    return enableNotificationAnnouncePopup;
  }

  /**
   * @return enableNotificationPerWave
   */
  public boolean enableNotificationPerWave() {
    return enableNotificationPerWave;
  }

  /**
   * @return enableNotificationSettings
   */
  public boolean enableNotificationSettings() {
    return enableNotificationSettings;
  }

  /**
   * @return enableNubifMonkeyPunching
   */
  public boolean enableNubifMonkeyPunching() {
    return enableNubifMonkeyPunching;
  }

  /**
   * @return enableOneWave
   */
  public boolean enableOneWave() {
    return enableOneWave;
  }

  /**
   * @return enableOptimisticDigestArchiving
   */
  public boolean enableOptimisticDigestArchiving() {
    return enableOptimisticDigestArchiving;
  }

  /**
   * @return enableParticipantDiffOnOpen
   */
  public boolean enableParticipantDiffOnOpen() {
    return enableParticipantDiffOnOpen;
  }

  /**
   * @return enableParticipantRoles
   */
  public boolean enableParticipantRoles() {
    return enableParticipantRoles;
  }

  /**
   * @return enablePlaybackRestoration
   */
  public boolean enablePlaybackRestoration() {
    return enablePlaybackRestoration;
  }

  /**
   * @return enablePrintButton
   */
  public boolean enablePrintButton() {
    return enablePrintButton;
  }

  /**
   * @return enablePrintCtrlP
   */
  public boolean enablePrintCtrlP() {
    return enablePrintCtrlP;
  }

  /**
   * @return enablePrintMenuItem
   */
  public boolean enablePrintMenuItem() {
    return enablePrintMenuItem;
  }

  /**
   * @return enableQuickBlipDelete
   */
  public boolean enableQuickBlipDelete() {
    return enableQuickBlipDelete;
  }

  /**
   * @return enableRefinement
   */
  public boolean enableRefinement() {
    return enableRefinement;
  }

  /**
   * @return enableRegexHooks
   */
  public boolean enableRegexHooks() {
    return enableRegexHooks;
  }

  /**
   * @return enableRemoveParticipant
   */
  public boolean enableRemoveParticipant() {
    return enableRemoveParticipant;
  }

  /**
   * @return enableReplyBox
   */
  public boolean enableReplyBox() {
    return enableReplyBox;
  }

  /**
   * @return enableRosy
   */
  public boolean enableRosy() {
    return enableRosy;
  }

  /**
   * @return enableScrolly
   */
  public boolean enableScrolly() {
    return enableScrolly;
  }

  /**
   * @return enableSearchDragDrop
   */
  public boolean enableSearchDragDrop() {
    return enableSearchDragDrop;
  }

  /**
   * @return enableSearchPanel
   */
  public boolean enableSearchPanel() {
    return enableSearchPanel;
  }

  /**
   * @return enableSeenVersioning
   */
  public boolean enableSeenVersioning() {
    return enableSeenVersioning;
  }

  /**
   * @return enableSelectionMenu
   */
  public boolean enableSelectionMenu() {
    return enableSelectionMenu;
  }

  /**
   * @return enableSimpleDigest
   */
  public boolean enableSimpleDigest() {
    return enableSimpleDigest;
  }

  /**
   * @return enableSpellAutocorrect
   */
  public boolean enableSpellAutocorrect() {
    return enableSpellAutocorrect;
  }

  /**
   * @return enableSpelly
   */
  public boolean enableSpelly() {
    return enableSpelly;
  }

  /**
   * @return enableStillUploadingWarning
   */
  public boolean enableStillUploadingWarning() {
    return enableStillUploadingWarning;
  }

  /**
   * @return enableTemplateLocales
   */
  public boolean enableTemplateLocales() {
    return enableTemplateLocales;
  }

  /**
   * @return enableTemplatedSearchPanelNewWave
   */
  public boolean enableTemplatedSearchPanelNewWave() {
    return enableTemplatedSearchPanelNewWave;
  }

  /**
   * @return enableTemplatedWelcomePanel
   */
  public boolean enableTemplatedWelcomePanel() {
    return enableTemplatedWelcomePanel;
  }

  /**
   * @return enableThumbnailMenu
   */
  public boolean enableThumbnailMenu() {
    return enableThumbnailMenu;
  }

  /**
   * @return enableToolbarCategories
   */
  public boolean enableToolbarCategories() {
    return enableToolbarCategories;
  }

  /**
   * @return enableTopPanel
   */
  public boolean enableTopPanel() {
    return enableTopPanel;
  }

  /**
   * @return enableTrustRequest
   */
  public boolean enableTrustRequest() {
    return enableTrustRequest;
  }

  /**
   * @return enableTrustyBlacklist
   */
  public boolean enableTrustyBlacklist() {
    return enableTrustyBlacklist;
  }

  /**
   * @return enableTutorialLocales
   */
  public boolean enableTutorialLocales() {
    return enableTutorialLocales;
  }

  /**
   * @return enableTypeToContinue
   */
  public boolean enableTypeToContinue() {
    return enableTypeToContinue;
  }

  /**
   * @return enableUndercurrentEditing
   */
  public boolean enableUndercurrentEditing() {
    return enableUndercurrentEditing;
  }

  /**
   * @return enableUndo
   */
  public boolean enableUndo() {
    return enableUndo;
  }

  /**
   * @return enableViewportStats
   */
  public boolean enableViewportStats() {
    return enableViewportStats;
  }

  /**
   * @return enableWavePanelHarness
   */
  public boolean enableWavePanelHarness() {
    return enableWavePanelHarness;
  }

  /**
   * @return enableWaveUndo
   */
  public boolean enableWaveUndo() {
    return enableWaveUndo;
  }

  /**
   * @return enableWaveUndoButtons
   */
  public boolean enableWaveUndoButtons() {
    return enableWaveUndoButtons;
  }

  /**
   * @return enableWaveUndoUi
   */
  public boolean enableWaveUndoUi() {
    return enableWaveUndoUi;
  }

  /**
   * @return enableWebSocketMode
   */
  public boolean enableWebSocketMode() {
    return enableWebSocketMode;
  }

  /**
   * @return enableWebdriverHook
   */
  public boolean enableWebdriverHook() {
    return enableWebdriverHook;
  }

  /**
   * @return enableWelcomePanelHooks
   */
  public boolean enableWelcomePanelHooks() {
    return enableWelcomePanelHooks;
  }

  /**
   * @return enableWelcomePanelTutorial
   */
  public boolean enableWelcomePanelTutorial() {
    return enableWelcomePanelTutorial;
  }

  /**
   * @return enableWelcomeWaveLocales
   */
  public boolean enableWelcomeWaveLocales() {
    return enableWelcomeWaveLocales;
  }

  /**
   * @return expandWelcomePanelTutorial
   */
  public boolean expandWelcomePanelTutorial() {
    return expandWelcomePanelTutorial;
  }

  /**
   * @return extensionsAllGroup
   */
  public String extensionsAllGroup() {
    return extensionsAllGroup;
  }

  /**
   * @return extensionsFeaturedGroup
   */
  public String extensionsFeaturedGroup() {
    return extensionsFeaturedGroup;
  }

  /**
   * @return failFastOnUnauthorisedEdits
   */
  public boolean failFastOnUnauthorisedEdits() {
    return failFastOnUnauthorisedEdits;
  }

  /**
   * @return feedbackUrl
   */
  public String feedbackUrl() {
    return feedbackUrl;
  }

  /**
   * @return followAllWaves
   */
  public boolean followAllWaves() {
    return followAllWaves;
  }

  /**
   * @return forceNewWelcomePanel
   */
  public boolean forceNewWelcomePanel() {
    return forceNewWelcomePanel;
  }

  /**
   * @return forceShowNotificationAnnouncePopup
   */
  public boolean forceShowNotificationAnnouncePopup() {
    return forceShowNotificationAnnouncePopup;
  }

  /**
   * @return gviewProviderId
   */
  public String gviewProviderId() {
    return gviewProviderId;
  }

  /**
   * @return gviewUrl
   */
  public String gviewUrl() {
    return gviewUrl;
  }

  /**
   * @return hideBlueLineReplies
   */
  public boolean hideBlueLineReplies() {
    return hideBlueLineReplies;
  }

  /**
   * @return hideReplyButton
   */
  public boolean hideReplyButton() {
    return hideReplyButton;
  }

  /**
   * @return hiringMessage
   */
  public String hiringMessage() {
    return hiringMessage;
  }

  /**
   * @return idleTimeoutMillis
   */
  public int idleTimeoutMillis() {
    return idleTimeoutMillis;
  }

  /**
   * @return ignoreUdwErrors
   */
  public boolean ignoreUdwErrors() {
    return ignoreUdwErrors;
  }

  /**
   * @return inheritAccessRoles
   */
  public boolean inheritAccessRoles() {
    return inheritAccessRoles;
  }

  /**
   * @return initialRpcBackoffMs
   */
  public int initialRpcBackoffMs() {
    return initialRpcBackoffMs;
  }

  /**
   * @return inviteByMailHelpUrl
   */
  public String inviteByMailHelpUrl() {
    return inviteByMailHelpUrl;
  }

  /**
   * @return isInternalDogfoodInstance
   */
  public boolean isInternalDogfoodInstance() {
    return isInternalDogfoodInstance;
  }

  /**
   * @return knownIssuesNumber
   */
  public int knownIssuesNumber() {
    return knownIssuesNumber;
  }

  /**
   * @return layoutAnimationMs
   */
  public int layoutAnimationMs() {
    return layoutAnimationMs;
  }

  /**
   * @return learnMoreAboutNotificationsHelpUrl
   */
  public String learnMoreAboutNotificationsHelpUrl() {
    return learnMoreAboutNotificationsHelpUrl;
  }

  /**
   * @return listEmailContacts
   */
  public boolean listEmailContacts() {
    return listEmailContacts;
  }

  /**
   * @return loadOrCreateSettingsWaves
   */
  public boolean loadOrCreateSettingsWaves() {
    return loadOrCreateSettingsWaves;
  }

  /**
   * @return logoHeight
   */
  public int logoHeight() {
    return logoHeight;
  }

  /**
   * @return logoUrl
   */
  public String logoUrl() {
    return logoUrl;
  }

  /**
   * @return logoWidth
   */
  public int logoWidth() {
    return logoWidth;
  }

  /**
   * @return maxCalloutParticipants
   */
  public int maxCalloutParticipants() {
    return maxCalloutParticipants;
  }

  /**
   * @return maxContactsDesktop
   */
  public int maxContactsDesktop() {
    return maxContactsDesktop;
  }

  /**
   * @return maxContactsMobile
   */
  public int maxContactsMobile() {
    return maxContactsMobile;
  }

  /**
   * @return maxNumberOfPings
   */
  public int maxNumberOfPings() {
    return maxNumberOfPings;
  }

  /**
   * @return maxPrefetchBurstRate
   */
  public int maxPrefetchBurstRate() {
    return maxPrefetchBurstRate;
  }

  /**
   * @return maxPrefetchSteadyRate
   */
  public double maxPrefetchSteadyRate() {
    return maxPrefetchSteadyRate;
  }

  /**
   * @return maxRpcBackoffMs
   */
  public int maxRpcBackoffMs() {
    return maxRpcBackoffMs;
  }

  /**
   * @return maxRpcBurstRate
   */
  public int maxRpcBurstRate() {
    return maxRpcBurstRate;
  }

  /**
   * @return maxRpcSteadyRate
   */
  public double maxRpcSteadyRate() {
    return maxRpcSteadyRate;
  }

  /**
   * @return minRpcRetryTime
   */
  public int minRpcRetryTime() {
    return minRpcRetryTime;
  }

  /**
   * @return mungeDomains
   */
  public String mungeDomains() {
    return mungeDomains;
  }

  /**
   * @return noIndentedReplies
   */
  public boolean noIndentedReplies() {
    return noIndentedReplies;
  }

  /**
   * @return noUdwAuthors
   */
  public String noUdwAuthors() {
    return noUdwAuthors;
  }

  /**
   * @return numParticipantSuggestions
   */
  public int numParticipantSuggestions() {
    return numParticipantSuggestions;
  }

  /**
   * @return numShortNameContacts
   */
  public int numShortNameContacts() {
    return numShortNameContacts;
  }

  /**
   * @return pingType
   */
  public String pingType() {
    return pingType;
  }

  /**
   * @return playbackPrefetchDelay
   */
  public int playbackPrefetchDelay() {
    return playbackPrefetchDelay;
  }

  /**
   * @return preserveSelectionOnEdit
   */
  public boolean preserveSelectionOnEdit() {
    return preserveSelectionOnEdit;
  }

  /**
   * @return profilePictureGadgetUrl
   */
  public String profilePictureGadgetUrl() {
    return profilePictureGadgetUrl;
  }

  /**
   * @return reconnectionFudgeTime
   */
  public int reconnectionFudgeTime() {
    return reconnectionFudgeTime;
  }

  /**
   * @return refreshContactsDelaySeconds
   */
  public int refreshContactsDelaySeconds() {
    return refreshContactsDelaySeconds;
  }

  /**
   * @return removeParticipantAccessCheckMs
   */
  public int removeParticipantAccessCheckMs() {
    return removeParticipantAccessCheckMs;
  }

  /**
   * @return renderAllRepliesInline
   */
  public boolean renderAllRepliesInline() {
    return renderAllRepliesInline;
  }

  /**
   * @return replaceAllWithPublic
   */
  public boolean replaceAllWithPublic() {
    return replaceAllWithPublic;
  }

  /**
   * @return robotDomains
   */
  public String robotDomains() {
    return robotDomains;
  }

  /**
   * @return sanityCheckerTimeoutMs
   */
  public int sanityCheckerTimeoutMs() {
    return sanityCheckerTimeoutMs;
  }

  /**
   * @return schedulerKnobs
   */
  public boolean schedulerKnobs() {
    return schedulerKnobs;
  }

  /**
   * @return scrollyFlatSpeed
   */
  public int scrollyFlatSpeed() {
    return scrollyFlatSpeed;
  }

  /**
   * @return scrollyFlatThreshold
   */
  public int scrollyFlatThreshold() {
    return scrollyFlatThreshold;
  }

  /**
   * @return scrollyGradient
   */
  public int scrollyGradient() {
    return scrollyGradient;
  }

  /**
   * @return scrubReferrers
   */
  public boolean scrubReferrers() {
    return scrubReferrers;
  }

  /**
   * @return searchEmailContacts
   */
  public boolean searchEmailContacts() {
    return searchEmailContacts;
  }

  /**
   * @return settingsAvailableLanguages
   */
  public String settingsAvailableLanguages() {
    return settingsAvailableLanguages;
  }

  /**
   * @return showBiDiButtons
   */
  public boolean showBiDiButtons() {
    return showBiDiButtons;
  }

  /**
   * @return showGadgetSetting
   */
  public boolean showGadgetSetting() {
    return showGadgetSetting;
  }

  /**
   * @return showLanguageSetting
   */
  public boolean showLanguageSetting() {
    return showLanguageSetting;
  }

  /**
   * @return showPublicParticipant
   */
  public boolean showPublicParticipant() {
    return showPublicParticipant;
  }

  /**
   * @return showScrollySetting
   */
  public boolean showScrollySetting() {
    return showScrollySetting;
  }

  /**
   * @return showTrustUrlsSetting
   */
  public boolean showTrustUrlsSetting() {
    return showTrustUrlsSetting;
  }

  /**
   * @return slowTaskBucketCutoff
   */
  public int slowTaskBucketCutoff() {
    return slowTaskBucketCutoff;
  }

  /**
   * @return slowTaskMinMsCutoff
   */
  public int slowTaskMinMsCutoff() {
    return slowTaskMinMsCutoff;
  }

  /**
   * @return slowTasksReported
   */
  public int slowTasksReported() {
    return slowTasksReported;
  }

  /**
   * @return spellCorrectHighThreshold
   */
  public double spellCorrectHighThreshold() {
    return spellCorrectHighThreshold;
  }

  /**
   * @return spellCorrectThreshold
   */
  public double spellCorrectThreshold() {
    return spellCorrectThreshold;
  }

  /**
   * @return spellMenuDelayMs
   */
  public int spellMenuDelayMs() {
    return spellMenuDelayMs;
  }

  /**
   * @return suggestionPollInterval
   */
  public int suggestionPollInterval() {
    return suggestionPollInterval;
  }

  /**
   * @return templateLoadTimeoutMs
   */
  public int templateLoadTimeoutMs() {
    return templateLoadTimeoutMs;
  }

  /**
   * @return uixImageProxyUrl
   */
  public String uixImageProxyUrl() {
    return uixImageProxyUrl;
  }

  /**
   * @return useAttachmentDataDocuments
   */
  public boolean useAttachmentDataDocuments() {
    return useAttachmentDataDocuments;
  }

  /**
   * @return useBackendContacts
   */
  public boolean useBackendContacts() {
    return useBackendContacts;
  }

  /**
   * @return useBackgroundWavePaging
   */
  public boolean useBackgroundWavePaging() {
    return useBackgroundWavePaging;
  }

  /**
   * @return useColoredCarets
   */
  public boolean useColoredCarets() {
    return useColoredCarets;
  }

  /**
   * @return useConversationModel
   */
  public boolean useConversationModel() {
    return useConversationModel;
  }

  /**
   * @return useDiffOnOpen
   */
  public boolean useDiffOnOpen() {
    return useDiffOnOpen;
  }

  /**
   * @return useExtensionWaves
   */
  public boolean useExtensionWaves() {
    return useExtensionWaves;
  }

  /**
   * @return useFancyCursorBias
   */
  public boolean useFancyCursorBias() {
    return useFancyCursorBias;
  }

  /**
   * @return useFollow
   */
  public boolean useFollow() {
    return useFollow;
  }

  /**
   * @return useHistoryServerForPlayback
   */
  public boolean useHistoryServerForPlayback() {
    return useHistoryServerForPlayback;
  }

  /**
   * @return useIdleDetector
   */
  public boolean useIdleDetector() {
    return useIdleDetector;
  }

  /**
   * @return useLineContainer
   */
  public boolean useLineContainer() {
    return useLineContainer;
  }

  /**
   * @return useNewBlipStructure
   */
  public boolean useNewBlipStructure() {
    return useNewBlipStructure;
  }

  /**
   * @return useNewContactPicker
   */
  public boolean useNewContactPicker() {
    return useNewContactPicker;
  }

  /**
   * @return useParticipantPanelDragDrop
   */
  public boolean useParticipantPanelDragDrop() {
    return useParticipantPanelDragDrop;
  }

  /**
   * @return useParticipantSuggestion
   */
  public boolean useParticipantSuggestion() {
    return useParticipantSuggestion;
  }

  /**
   * @return usePresentationModel
   */
  public boolean usePresentationModel() {
    return usePresentationModel;
  }

  /**
   * @return usePrivateGadgetStates
   */
  public boolean usePrivateGadgetStates() {
    return usePrivateGadgetStates;
  }

  /**
   * @return useProfileWaves
   */
  public boolean useProfileWaves() {
    return useProfileWaves;
  }

  /**
   * @return useSemanticCopyPaste
   */
  public boolean useSemanticCopyPaste() {
    return useSemanticCopyPaste;
  }

  /**
   * @return useWavePaging
   */
  public boolean useWavePaging() {
    return useWavePaging;
  }

  /**
   * @return useWebkitCompositionEvents
   */
  public boolean useWebkitCompositionEvents() {
    return useWebkitCompositionEvents;
  }

  /**
   * @return useWhitelistInEditor
   */
  public boolean useWhitelistInEditor() {
    return useWhitelistInEditor;
  }

  /**
   * @return validateLocalOps
   */
  public boolean validateLocalOps() {
    return validateLocalOps;
  }

  /**
   * @return waveCacheTimeToEvict
   */
  public int waveCacheTimeToEvict() {
    return waveCacheTimeToEvict;
  }

  /**
   * @return waveFetchTimeout
   */
  public int waveFetchTimeout() {
    return waveFetchTimeout;
  }

  /**
   * @return waveLoadingIndicator
   */
  public boolean waveLoadingIndicator() {
    return waveLoadingIndicator;
  }

  /**
   * @return wavePageRatio
   */
  public double wavePageRatio() {
    return wavePageRatio;
  }

  /**
   * @return waveUserDomain
   */
  public String waveUserDomain() {
    return waveUserDomain;
  }

  /**
   * @return waveletSyncIndicatorTimeoutMs
   */
  public int waveletSyncIndicatorTimeoutMs() {
    return waveletSyncIndicatorTimeoutMs;
  }

  /**
   * @return welcomePanelTemplateCaptions
   */
  public String welcomePanelTemplateCaptions() {
    return welcomePanelTemplateCaptions;
  }

  /**
   * @return welcomePanelTemplateIcons
   */
  public String welcomePanelTemplateIcons() {
    return welcomePanelTemplateIcons;
  }

  /**
   * @return welcomePanelTemplateWaves
   */
  public String welcomePanelTemplateWaves() {
    return welcomePanelTemplateWaves;
  }

  /**
   * @return welcomePanelTutorialCaptions
   */
  public String welcomePanelTutorialCaptions() {
    return welcomePanelTutorialCaptions;
  }

  /**
   * @return welcomePanelTutorialIcons
   */
  public String welcomePanelTutorialIcons() {
    return welcomePanelTutorialIcons;
  }

  /**
   * @return welcomePanelTutorialWaves
   */
  public String welcomePanelTutorialWaves() {
    return welcomePanelTutorialWaves;
  }

  /**
   * @return welcomeWaveId
   */
  public String welcomeWaveId() {
    return welcomeWaveId;
  }

  /**
   * 
   * RENDERING
   * 
   * Prerendered upper screen number
   * Number of screens that must be rendered additionally above the visible screen.
   *
   * @return prerenderedUpperScreenNumber
   */
  public double prerenderedUpperScreenNumber() {
    return prerenderedUpperScreenNumber;
  }

  /**
   * Prerendered lower screen number
   * Number of screens that must be rendered additionally below the visible screen.
   *
   * @return prerenderedLowerScreenNumber
   */
  public double prerenderedLowerScreenNumber() {
    return prerenderedLowerScreenNumber;
  }

  /**
   * Supplement update delay
   * Delay for saving state to the supplement (in milliseconds).
   *
   * @return supplementUpdateDelayMs
   */
  public int supplementUpdateDelayMs() {
    return supplementUpdateDelayMs;
  }

  /**
   * Immediate render scroll speed
   * The scrolling speed after which immediate rendering is possible (in pixels per second).
   *
   * @return immediateRenderScrollSpeedPxS
   */
  public double immediateRenderScrollSpeedPxS() {
    return immediateRenderScrollSpeedPxS;
  }

  /**
   * After scroll render delay
   * Delay of start rendering after scrolling (in milliseconds).
   *
   * @return afterScrollRenderDelayMs
   */
  public int afterScrollRenderDelayMs() {
    return afterScrollRenderDelayMs;
  }

  /**
   * 
   * GADGETS
   * 
   * Gadget server URL
   * Used to construct gadget iframe URL directly without sending POST to server to receive metadata.
   * Format: "<domain>:<port>/<path>"
   * Example: "gadgets.wiab.pro:80/gadgets"
   * Empty string (default value) means that iframe URL should be taken from metadata fetched from server.
   *
   * @return gadgetServerUrl
   */
  public String gadgetServerUrl() {
    return gadgetServerUrl;
  }

  /**
   * Gadget relay path
   *
   * @return gadgetRelayPath
   */
  public String gadgetRelayPath() {
    return gadgetRelayPath;
  }

  /**
   * Gadget RPC path
   * Location of the RPC JavaScript code to be loaded into the client code.
   * This is the standard Gadget library to support RPCs.
   *
   * @return gadgetRpcPath
   */
  public String gadgetRpcPath() {
    return gadgetRpcPath;
  }

  /**
   * Gadget metadata lifetime
   * How much time gadget metadata can be kept in the cache (in milliseconds).
   *
   * @return gadgetMetadataLifetimeMs
   */
  public int gadgetMetadataLifetimeMs() {
    return gadgetMetadataLifetimeMs;
  }

  /**
   * 
   * DEBUG
   * 
   * Client debug flag
   * Possible values:
   * - on, if client debug is on and debug frame should be displayed in the bottom of the wave screen
   * - off, if client debug is off and debug frame shouldn't be displayed
   * - default, if client debug state depends on compilation rules (developer/production mode)
   *
   * @return enableClientDebug
   */
  public EnableClientDebug enableClientDebug() {
    return enableClientDebug;
  }
}

