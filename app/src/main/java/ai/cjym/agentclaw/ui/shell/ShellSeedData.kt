package ai.cjym.agentclaw.ui.shell

import ai.cjym.agentclaw.i18n.uiText

import ai.inmo.core_common.utils.context.AppProvider
import ai.cjym.agentclaw.R
import ai.cjym.agentclaw.ui.shell.ideas.IdeaTemplate
import ai.cjym.agentclaw.ui.shell.schedule.ScheduleStatus
import ai.cjym.agentclaw.ui.shell.schedule.ScheduledTaskUiModel

object ShellSeedData {
    fun ideaTemplates(): List<IdeaTemplate> {
        return listOf(
        IdeaTemplate(
            id = "idea_skill_onboarding",
            title = uiText(ai.cjym.agentclaw.R.string.ui_world_cup_winner_prediction),
            subtitle = uiText(ai.cjym.agentclaw.R.string.ui_world_cup_winner_prediction),
            promptTemplate = "美加墨世界杯冠军预测",
            tags = listOf(uiText(ai.cjym.agentclaw.R.string.ui_automation), uiText(ai.cjym.agentclaw.R.string.ui_beginner)),
            category = IdeaCategory.AUTOMATION,
            accentColorRes = R.color.idea_soft_blue
        ),
        IdeaTemplate(
            id = "idea_life_assistant",
            title = uiText(ai.cjym.agentclaw.R.string.ui_popular_university_majors),
            subtitle = uiText(ai.cjym.agentclaw.R.string.ui_explore_popular_majors_and_universities),
            promptTemplate = "高考志愿热门专业和大学分析",
            tags = listOf(uiText(ai.cjym.agentclaw.R.string.ui_lifestyle), uiText(ai.cjym.agentclaw.R.string.ui_actions)),
            category = IdeaCategory.LIFE,
            accentColorRes = R.color.idea_soft_orange
        ),
        IdeaTemplate(
            id = "idea_docs",
            title = uiText(ai.cjym.agentclaw.R.string.ui_office_document_creation),
            subtitle = uiText(ai.cjym.agentclaw.R.string.ui_create_competitor_analyses_and_meeting_notes_with_one_prompt),
            promptTemplate = "帮我生成一份智能汽车行业办公文档助手模板，支持竞品分析、会议纪要和待办事项输出。",
            tags = listOf(uiText(ai.cjym.agentclaw.R.string.ui_work), uiText(ai.cjym.agentclaw.R.string.ui_documents)),
            category = IdeaCategory.WORK,
            accentColorRes = R.color.idea_soft_pink
        )
        )
    }

    fun scheduledTasks(): List<ScheduledTaskUiModel> {
        return listOf(
            ScheduledTaskUiModel(
                id = "task_morning_briefing",
                title = uiText(ai.cjym.agentclaw.R.string.ui_morning_briefing),
                summary = uiText(ai.cjym.agentclaw.R.string.ui_summarize_weather_calendar_and_tasks_daily_at_08_30),
                scheduleText = uiText(ai.cjym.agentclaw.R.string.ui_daily_at_08_30),
                status = ScheduleStatus.RUNNING,
                lastRunAt = uiText(ai.cjym.agentclaw.R.string.ui_today_at_08_30),
                nextRunAt = uiText(ai.cjym.agentclaw.R.string.ui_tomorrow_at_08_30),
                enabled = true
            ),
            ScheduledTaskUiModel(
                id = "task_doc_digest",
                title = uiText(ai.cjym.agentclaw.R.string.ui_document_digest),
                summary = uiText(ai.cjym.agentclaw.R.string.ui_summarize_document_updates_at_18_00_on_weekdays),
                scheduleText = uiText(ai.cjym.agentclaw.R.string.ui_weekdays_at_18_00),
                status = ScheduleStatus.PAUSED,
                lastRunAt = uiText(ai.cjym.agentclaw.R.string.ui_yesterday_at_18_00),
                nextRunAt = uiText(ai.cjym.agentclaw.R.string.ui_paused),
                enabled = false
            ),
            ScheduledTaskUiModel(
                id = "task_weekly_review",
                title = uiText(ai.cjym.agentclaw.R.string.ui_weekly_report_draft),
                summary = uiText(ai.cjym.agentclaw.R.string.ui_compile_work_records_into_a_report_every_friday),
                scheduleText = uiText(ai.cjym.agentclaw.R.string.ui_fridays_at_17_00),
                status = ScheduleStatus.COMPLETED,
                lastRunAt = uiText(ai.cjym.agentclaw.R.string.ui_last_friday_at_17_00),
                nextRunAt = uiText(ai.cjym.agentclaw.R.string.ui_this_friday_at_17_00),
                enabled = true
            )
        )
    }
}

enum class IdeaCategory {
    ALL,
    WORK,
    AUTOMATION,
    LIFE
}
