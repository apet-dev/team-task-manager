export interface UpdateTask {
    title: string;
    description: string;
    priority: string;
    deadline: string;
    assignee: string;
    createdBy: string;
}

export type UpdateTaskPayload = UpdateTask;