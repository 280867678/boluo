package com.example.boluouitest2zhibo.Fragment.bus;



/* loaded from: classes10.dex */
public interface EventBusHub {
    public static final String AGENT_DOC = "agent_doc";
    public static final String ALIPAY_BIND_SUCCESS = "alipay_bind_success";
    public static final String ARGS_ACTRESS_INFO = "args_actress_info";
    public static final String ARGS_TITLE = "args_title";
    public static final String ARGS_TYPE_ID = "args_type_id";
    public static final String ARGS_VIDEO_TYPE = "args_video_type";
    public static final String AVATAR_URL = "avatar_url";
    public static final String BACK = "back";
    public static final String BALANCE = "balance";
    public static final String BANK_BIND_SUCCESS = "bank_bind_success";
    public static final String BUY_RESULT = "buy_result";
    public static final String CASH = "cash";
    public static final String CASH_IN_CONFIG = "cash_in_config";
    public static final String CLEAR_PROMOTION_DATA = "clear_promotion_data";
    public static final String CLEAR_RED_POINT = "clear_red_point";
    public static final String CLOSE_ACTIVITY = "close_activity";
    public static final String CLOSE_BUY = "close_buy";
    public static final String CLOSE_GAME = "close_game";
    public static final String CLOSE_KEYBOARD = "close_Keyboard";
    public static final String CLOSE_LOGIN = "close_login";
    public static final String CLOSE_MODIFY_PASSWORD = "close_modify_password";
    public static final String CLOSE_PASSWORD = "close_password";
    public static final String CLOSE_REGISTER = "close_register";
    public static final String CLOSE_SELECT_PAY = "close_select_pay";
    public static final String CLOSE_SET_PASSWORD = "close_modify_password";
    public static final String COLLECT_REFRESH = "collect_refresh";
    public static final String COUNTRY_NUM = "country_num";
    public static final String CUT_VIDEO = "cut_video";
    public static final String DEFUALT_HISTORY_STATUS = "defualt_history_status";
    public static final String DOWNLOAD_VIDEO = "download_video";
    public static final String FEEDBACK_HISTORY = "feedback_history";
    public static final String FEEDBACK_ORDER_ID = "feedback_order_id";
    public static final String FIND_AS_ACTIVITY = "find_as_activity";
    public static final String GAME_HISTORY_REFRESH = "game_history_refresh";
    public static final String HISTORY_DATA = "history_data";
    public static final String HISTORY_REFRESH = "history_refresh";
    public static final String HOME_GAME_SELECT = "home_game_select";
    public static final String JUMP_TO_REVIEW = "jump_to_review";
    public static final String JUMP_TO_VIP = "jump_to_vip";
    public static final String MY_BALANCE = "my_balance";
    public static final String NOTICE_MESSAGE = "notice_message";
    public static final String OPEN_LOGIN_DIALOG = "open_login_dialog";
    public static final String PLAY_TYPE = "play_type";
    public static final String QUOTA_CONVERSION_INTO = "quota_conversion_into";
    public static final String QUOTA_CONVERSION_OUT = "quota_conversion_out";
    public static final String REFRESH_ABLUM_DOWN_DATA = "refresh_ablum_down_data";
    public static final String REFRESH_AD = "refresh_ad";
    public static final String REFRESH_APPLY_MOVIE_COMMENT_DATA = "refresh_apply_movie_comment_data";
    public static final String REFRESH_APPLY_MOVIE_PAGE_DATA = "refresh_apply_movie_page_data";
    public static final String REFRESH_BALANCE = "refresh_balance";
    public static final String REFRESH_BEST_MOVIE_ID = "refresh_best_movie_id";
    public static final String REFRESH_BINDERC = "refresh_binderc";
    public static final String REFRESH_CODE = "refresh_code";
    public static final String REFRESH_COMMUNITY_DATA = "refresh_community_data";
    public static final String REFRESH_DELETE_CACHE = "refresh_cache";
    public static final String REFRESH_DOWN_DATA = "refresh_down_data";
    public static final String REFRESH_ERROR_ID_DATA = "refresh_error_id_data";
    public static final String REFRESH_FEEDBACK = "refresh_feedback";
    public static final String REFRESH_FEEDBACK_ORDER = "refresh_feedback_order";
    public static final String REFRESH_FEEDBACK_RED = "refresh_feedback_red";
    public static final String REFRESH_GAME_LIKE = "refresh_game_like";
    public static final String REFRESH_HISTROY = "refresh_histroy";
    public static final String REFRESH_INDEX_CHANNEL = "refresh_index_channel";
    public static final String REFRESH_LF_DATA = "refresh_lf_data";
    public static final String REFRESH_MAIN_ADD_CHANNEL = "refresh_main_add_channel";
    public static final String REFRESH_MAIN_CHANNEL = "refresh_main_channel";
    public static final String REFRESH_MAIN_RESET_CHANNEL = "refresh_main_reset_channel";
    public static final String REFRESH_ORDER_INFO = "refresh_order_info";
    public static final String REFRESH_PROMOTION = "refresh_promotion";
    public static final String REFRESH_TITLE_NUM = "refresh_title_num";
    public static final String REFRESH_UPLAOD_REVIEW_DATA = "refresh_uplaod_review_data";
    public static final String REFRESH_UPLOAD_COUNT = "refresh_upload_count";
    public static final String REFRESH_USERINFO = "refresh_userInfo";
    public static final String REFRESH_USERINFO_UI = "refresh_userInfo_ui";
    public static final String REFRESH_VIP_BUY_DATA = "refresh_vip_buy_data";
    public static final String REFRESH_VIP_BUY_SUCCESS = "refresh_vip_buy_success";
    public static final String REFRESH_WALLET = "refresh_wallet";
    public static final String REFRESH_WALLET_BALANCE = "refresh_wallet_balance";
    public static final String REFRESH_WORKS_DATA = "refresh_works_data";
    public static final String REGISTER_DIALOG_SHOW = "register_dialog_show";
    public static final String REQUEST_ORIENTATION_PORTRAIT = "REQUEST_ORIENTATION_PORTRAIT";
    public static final String SAVE_HISTORY_DATA = "save_history_data";
    public static final String SEARCH_APPLY_MOVIE_CLEAR = "search_apply_movie_clear";
    public static final String SEARCH_APPLY_MOVIE_NUM = "search_apply_movie_num";
    public static final String SEARCH_AS_ACTIVITY = "search_as_activity";
    public static final String SEARCH_HOT = "search_hot";
    public static final String SEARCH_RESULT = "search_result";
    public static final String SEARCH_RESULT_BY_NAME = "search_result_by_name";
    public static final String SEARCH_TAG = "search_tag";
    public static final String SEARCH_TITLE = "search_title";
    public static final String SEARCH_TYPE = "search_type";
    public static final String SHORT_VIDEO_BACK = "short_video_back";
    public static final String START_UPLOAD_ACTIVITY = "start_upload_activity";
    public static final String STATUS_BAR_COLOR = "status_bar_color";
    public static final String SUBMIT_FEEDBACK = "submit_feedback";
    public static final String SVIDEO_SMOLLTH = "svideo_smollth";
    public static final String TITLE_EDIT_CHANGE = "title_edit_change";
    public static final String UPLOAD_EDIT = "upload_edit";
    public static final String UPLOAD_EXPLANATION = "upload_explanation";
    public static final String VERIFICATION_SUCCESS = "verification_success";
    public static final String WORK_ORDER_CLOSE = "work_order_close";

    /* loaded from: classes10.dex */
    public interface ACTRESS {
        public static final String REFRESH_INTRO_LIST = "refresh_intro_list";
    }

    /* renamed from: com.seven.movie.commonsdk.core.EventBusHub$AD */
    /* loaded from: classes10.dex */
    public interface AbstractC4271AD {
        public static final String CLICK_BOOT_ADS = "click_boot_ads";
        public static final String CLICK_BOOT_ADS_RECORD = "click_boot_ads_record";
    }

    /* loaded from: classes10.dex */
    public interface BANNER {
        public static final String START_TURN = "start_turn";
        public static final String STOP_TURN = "stop_turn";
    }

    /* loaded from: classes10.dex */
    public interface BASE {
        public static final String ENTER_NEW_PAGE = "enter_new_page";
    }

    /* loaded from: classes10.dex */
    public interface COLLECT {
        public static final String COLLECT_ACTION_ACTRESS = "collect_action_actress";
        public static final String COLLECT_ACTION_ACTRESS_DETAIL = "COLLECT_ACTION_ACTRESS_DETAIL";
        public static final String COLLECT_ACTION_ACTRESS_INFO = "collect_action_actress_info";
        public static final String COLLECT_ACTION_ACTRESS_PAGE = "collect_action_actress_page";
        public static final String COLLECT_ACTION_ADD = "collect_action_add";
        public static final String COLLECT_ACTION_AVTYPE = "collect_action_avtype";
        public static final String COLLECT_ACTION_AVTYPE_PAGE = "collect_action_avtype_page";
        public static final String COLLECT_ACTION_AV_CLASSIFY = "collect_action_av_classify";
        public static final String COLLECT_ACTION_FILTER_AV = "collect_action_filter_av";
        public static final String COLLECT_ACTION_FILTER_SVEDIO = "collect_action_filter_svedio";
        public static final String COLLECT_ACTION_HISRTORY_AV = "collect_action_hisrtory_av";
        public static final String COLLECT_ACTION_HISRTORY_SVEDIO = "collect_action_hisrtory_svedio";
        public static final String COLLECT_ACTION_PLAYER_ACTRESS = "collect_action_player_actress";
        public static final String COLLECT_ACTION_PLAYER_AV_LIKE = "collect_action_player_av_like";
        public static final String COLLECT_ACTION_PLAYER_SV_LIKE = "collect_action_player_sv_like";
        public static final String COLLECT_ACTION_PLAYER_VIDEO = "collect_action_video";
        public static final String COLLECT_ACTION_REMOVE = "collect_action_remove";
        public static final String COLLECT_ACTION_SEARCH_AV = "collect_action_search_av";
        public static final String COLLECT_ACTION_SEARCH_SVEDIO = "collect_action_search_svedio";
        public static final String COLLECT_ACTION_SVIDEO_CLASSIFY = "collect_action_svideo_classify";
        public static final String COLLECT_ACTION_SVIDE_TYPE = "collect_action_svide_type";
        public static final String COLLECT_ACTION_SVIDE_TYPE_PAGE = "collect_action_svide_type_page";
    }

    /* loaded from: classes10.dex */
    public interface Community {
        public static final String DETAIL_DATA = "community_detail_data";
        public static final String DETAIL_PAGE_ID = "community_page_id";
        public static final String DETAIL_POSITION = "detail_position";
        public static final String DETAIL_POST = "detail_post";
        public static final String DETAIL_POSTS_ID = "community_detail_id";
        public static final String LIKE_REMOVE = "community_like_remove";
        public static final String POSTS_STATE = "community_posts_state";
        public static final String QUERY_TYPE = "community_query_type";
        public static final String TAG_DATA = "community_tag_detail_data";
        public static final String UP_ID = "community_up_id";
    }

    /* loaded from: classes10.dex */
    public interface DOWN {
        public static final String DOWNLOAD_DATA = "download_data";
        public static final String DOWNLOAD_KEY = "download_key";
    }

    /* loaded from: classes10.dex */
    public interface DownloadTag {
        public static final String DOWNLOADING_STATE_CHANGE = "downloading_state_change";
        public static final String DOWN_DELETE = "down_delete";
        public static final String DOWN_FINISH = "down_finish";
        public static final String DOWN_LOAD = "down_load";
        public static final String DOWN_REFRESH_ALL = "down_refresh_all";
        public static final String DOWN_REFRESH_PARALLEL_COUNT = "down_refresh_parallel_count";
        public static final String DOWN_UPDATE = "down_update";
    }

    /* loaded from: classes10.dex */
    public interface GAME {
        public static final String CLOSE_QUOTA = "close_quota";
        public static final String ERROR = "error";
        public static final String GAME_REFRESH = "game_refresh";
        public static final String LOGOUT = "logout";
        public static final String MODEL = "model";
        public static final String PAGE_TO = "page_to";
        public static final String USERINFO = "userinfo";
    }

    /* loaded from: classes10.dex */
    public interface GIF {
        public static final String GIF_PLAYING = "GIF_PLAYING";
    }

    /* loaded from: classes10.dex */
    public interface HOME {
        public static final String PAGE_SELECT = "home_page_select";
    }

    /* loaded from: classes10.dex */
    public interface MAIN {
        public static final String AGS_COMPONENT_BACK = "ags_component_back";
        public static final String AGS_COMPONENT_BOTTOM_BACK = "ags_component_bottom_back";
        public static final String AGS_COMPONENT_BOTTOM_TEXT = "ags_component_bottom_text";
        public static final String AGS_COMPONENT_TITLE = "ags_component_title";
        public static final String BACK_TO_MAIN_NO_HOME = "back_to_main_no_home";
        public static final String CHANNEL_PKG_NOT_EXIST = "channel_pkg_not_exist";
        public static final String INIT_APP_BASE_DATA = "init_app_base_data";
        public static final String INIT_APP_BASE_DATA_ERROR = "init_app_base_data_error";
        public static final int LAUNCHER_TYPE_CANCEL_ACCOUNT = 4;
        public static final int LAUNCHER_TYPE_JUST_RELOAD_PAGE = 5;
        public static final int LAUNCHER_TYPE_LOGIN = 1;
        public static final int LAUNCHER_TYPE_LOGOUT = 2;
        public static final int LAUNCHER_TYPE_NORMAL = 0;
        public static final int LAUNCHER_TYPE_REGISTER = 3;
        public static final String NEW_USER_ACCOUNT_VALIDATE = "new_user_account_validate";
        public static final String NOTICE_TOP_AD = "notice_top_ad";
        public static final String PAGE_TAB_TYPE_LOAD_AV = "page_tab_type_load_av";
        public static final String PAGE_TAB_TYPE_LOAD_SVIDEO = "page_tab_type_load_svideo";
        public static final String PAGE_TO_CLASSIFY = "page_to_classify";
        public static final String PAGE_TO_INDEX_ID = "page_to_index_id";
        public static final String PAGE_TO_MENU_ID = "page_to_menu_id";
        public static final String PAGE_TO_PLAY_DETAIL_BACK = "page_to_play_detail_back";
        public static final String REFRESH_TIMBER_NOTICE_DATA = "refresh_timber_notice_data";
        public static final String RELOAD_PAGE_DATA = "reload_page_data";
        public static final int REQUEST_CODE_RELOAD_PAGE = 1000;
        public static final String RESUME_MAIN_PAGE = "resume_main_page";
        public static final String SCROLL_TOP_COMMNITY = "scroll_top_commnity";
        public static final String SCROLL_TOP_HOME = "scroll_top_home";
        public static final String SCROLL_TOP_LIVE = "scroll_top_live";
        public static final String SCROLL_TOP_MY = "scroll_top_my";
        public static final String SCROLL_TOP_SVIDEO = "scroll_top_svideo";
        public static final String SCROLL_TOP_UPOROMOTION = "scroll_top_uporomotion";
        public static final String THROWING_ICON = "throwing_icon";
    }

    /* loaded from: classes10.dex */
    public interface PLAYER_CONTAINER {
        public static final String BACK_ACTIVITY = "back_activity";
        public static final String ENTRY_ACTIVITY = "entry_activity";
        public static final String INTO_ACTIVITY = "into_activity";
    }

    /* loaded from: classes10.dex */
    public interface PLAYER_LOAD {
        public static final String COMPLETE = "load_complete";
        public static final String START = "load_start";
    }

    /* loaded from: classes10.dex */
    public interface PLAY_HELPER {
        public static final String CHANGE_URL = "change_url";
        public static final String STATE_PAUSE = "state_pause";
        public static final String STATE_PLAYING = "playing";
        public static final String STATE_STOP = "state_stop";
    }

    /* loaded from: classes10.dex */
    public interface PLAY_SCREEN {
        public static final String CLOSE_VIDEO = "close_video";
        public static final String CLOSE_VIDEO_BTN = "close_video_btn";
        public static final String CLOSE_VIDEO_FORCE_PAGE = "close_video_force_page";
        public static final String ENTRY_PLAY = "entry_play";
        public static final String FULL_TO_NORMAL = "full_to_normal";
        public static final String MINI_SIZE = "mini_size";
        public static final String NORMAL_TO_FULL = "normal_to_full";
    }

    /* loaded from: classes10.dex */
    public interface RED {
        public static final String BUY_VIP = "buy_vip";
        public static final String CHAT = "chat";
        public static final String DATA = "data";
        public static final String FEED_BACK = "feed_back";
        public static final String FIND = "find";
        public static final String LAUNCHER_PASSWORD = "launcher_password";
        public static final String MESSAGE = "message";
    }

    /* loaded from: classes10.dex */
    public interface SVIDEO {
        public static final String ATTENTION_CHANGE = "attention_change";
        public static final String LVIDEO_COMMENT_CHANGE = "lvideo_comment_change";
        public static final String LVIDEO_LIKE_CHANGE = "lvideo_like_change";
        public static final String REFRESH_END = "refresh_end";
        public static final String SORT_CLASSIFY_CHANGE = "sort_classify_change";
    }

    /* loaded from: classes10.dex */
    public interface SYS_MSG {
        public static final String ACCOUNT_CHANGE_TOKEN_ISNOT_USE = "account_change_token_isnot_use";
        public static final String MUSIC_VOLUME_CHANGED = "music_volume_changed";
        public static final String NET_MOBILE_CONNECTED = "net_mobile_connected";
        public static final String NET_ON_CONNECTED = "net_on_connected";
        public static final String NET_ON_DISCONNECTED = "net_on_disconnected";
        public static final String NET_WIFI_CONNECTED = "net_wifi_connected";
    }

    /* loaded from: classes10.dex */
    public interface UPLOAD {
        public static final String UPLOAD_SUCCESS = "upload_success";
    }

    /* loaded from: classes10.dex */
    public interface UP_PLAYER {
        public static final String BACK_PRESSED = "up_player_back_pressed";
        public static final String FINISH_PLAY = "up_finish_play";
        public static final String FINISH_SCREEN = "up_player_finish_screen";
        public static final String FULL_SCREEN = "up_player_full_screen";
        public static final String REFRESH_UP_UI = "up_player_refresh_up_ui";
        public static final String START_PLAY = "up_player_start_play";
    }

    /* loaded from: classes10.dex */
    public interface WALLET {
        public static final String CHARGE_RECORD_REFRESH = "charge_record_refresh";
        public static final String CLOSE_ACTIVITY = "close_activity";
        public static final String WALLET_BALANCE_REFRESH = "wallet_balance_refresh";
        public static final String WALLET_CASH = "wallet_cash";
    }
}

